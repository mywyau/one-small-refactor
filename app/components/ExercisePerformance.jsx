import { Timer } from "lucide-react";
import { useState } from "react";

const benchmarkWorkloads = new Map([
  ["contains-duplicate", "All values are distinct and shuffled, so the search cannot stop at an early duplicate."],
  ["group-anagrams", "Each group contains two five-letter anagrams. The matching words start in opposite halves of the input."],
  ["two-sum", "Only the last two entries sum to the target, so a pair-by-pair search reaches them late."],
]);

const inputSize = new Intl.NumberFormat("en-GB");

export function formatDuration(milliseconds) {
  if (!Number.isFinite(milliseconds) || milliseconds < 0) return null;
  if (milliseconds < 0.01) return "<0.01 ms";
  if (milliseconds < 10) return `${milliseconds.toFixed(2)} ms`;
  if (milliseconds < 1000) return `${Math.round(milliseconds)} ms`;
  return `${(milliseconds / 1000).toFixed(2)} s`;
}

function formatBenchmarkTime(milliseconds) {
  return milliseconds < 1 ? `${(milliseconds * 1000).toFixed(1)} µs` : formatDuration(milliseconds);
}

function workloadSize(size, kind) {
  if (kind === "checks") return `${inputSize.format(size)} scenario ${size === 1 ? "run" : "runs"}`;
  return `${inputSize.format(size)} elements`;
}

function BenchmarkResults({ samples, kind }) {
  const scaledInputs = kind === "input";
  return (
    <>
      <table className="benchmark-results">
        <caption className="sr-only">{scaledInputs ? "Median solution runtime by input size" : "Median solution runtime by scenario repetitions"}</caption>
        <thead><tr><th scope="col">{scaledInputs ? "Input size" : "Workload"}</th><th scope="col">Median time</th>{scaledInputs ? <th scope="col">Growth</th> : null}</tr></thead>
        <tbody>
          {samples.map(({ size, medianMs }, index) => {
            const previous = samples[index - 1]?.medianMs;
            const growth = previous >= 0.001 && medianMs >= 0.001 ? medianMs / previous : null;
            return (
              <tr key={size}>
                <th scope="row">{workloadSize(size, kind)}</th>
                <td>{formatBenchmarkTime(medianMs)}</td>
                {scaledInputs ? <td>{growth === null ? "—" : `${growth.toFixed(1)}×`}</td> : null}
              </tr>
            );
          })}
        </tbody>
      </table>
      {scaledInputs ? <p>Growth compares each time with the previous row. Doubling the input roughly doubles linear work and quadruples quadratic work. Times near zero can vary between runs.</p> : null}
    </>
  );
}

function AttemptChart({ exercise, disabled, onSelect }) {
  const [metric, setMetric] = useState(exercise.canBenchmark ? "benchmark" : "executionMs");
  const comparingBenchmarks = metric === "benchmark";
  const benchmarkSize = exercise.timings.reduce((size, { benchmark }) => Math.max(size, benchmark?.at(-1)?.size ?? 0), 0);
  const times = new Map(exercise.timings.map((timing) => [timing.attempt, comparingBenchmarks
    ? timing.benchmark?.find(({ size }) => size === benchmarkSize)?.medianMs
    : timing[metric]]));
  let maximum = 0;
  for (const time of times.values()) maximum = Math.max(maximum, time ?? 0);
  let description = "Test execution from each attempt’s latest passing run. Compilation and runner startup are outside the test timer.";
  if (metric === "durationMs") description = "Total time from each attempt’s latest passing run, including compilation and runner startup.";
  if (comparingBenchmarks) {
    description = benchmarkSize > 0
      ? `Median solution time for ${workloadSize(benchmarkSize, exercise.benchmarkKind)}.`
      : "Run the benchmark on a passing attempt to measure solution-only time.";
  }

  return (
    <figure className="attempt-chart" aria-labelledby="attempt-chart-title">
      <figcaption>
        <div className="attempt-chart-heading">
          <h3 id="attempt-chart-title">Compare attempts</h3>
          <select aria-label="Comparison metric" value={metric} onChange={(event) => setMetric(event.target.value)}>
            {exercise.canBenchmark ? <option value="benchmark">Solution execution</option> : null}
            <option value="executionMs">Test execution</option>
            <option value="durationMs">Total check time</option>
          </select>
        </div>
        <p>{description} Select an attempt to view its timings.</p>
      </figcaption>
      <ol>
        {[...exercise.attempts].reverse().map((attempt) => {
          const time = times.get(attempt);
          const width = maximum > 0 && time !== undefined ? time / maximum * 100 : 0;
          const formatted = comparingBenchmarks ? formatBenchmarkTime(time) : formatDuration(time);
          return (
            <li key={attempt}>
              <button type="button" disabled={disabled} aria-current={attempt === exercise.attempt ? "true" : undefined}
                onClick={() => onSelect(attempt)}>
                <span>Attempt {attempt}</span>
                <span className="attempt-chart-track" aria-hidden="true">
                  <span style={{ width: `${width}%` }} />
                </span>
                <span className="attempt-chart-value">{formatted ?? "Unmeasured"}</span>
              </button>
            </li>
          );
        })}
      </ol>
    </figure>
  );
}

export function SolutionBenchmark({ problemId, kind, samples, benchmark, pending, canRun, onRun, cancelButton }) {
  const workload = benchmarkWorkloads.get(problemId);
  const scaledInputs = kind === "input";

  return (
    <section className="solution-benchmark" aria-labelledby="solution-execution-title">
      <header className="panel-toolbar performance-benchmark-heading">
        <div className="performance-benchmark-intro">
          <h3 id="solution-execution-title">Solution execution</h3>
          <p id="run-benchmark-description">Runs the selected saved attempt against exercise inputs and times your code.</p>
        </div>
        {cancelButton ?? (
          <button className="primary-button run-benchmark-button" type="button" aria-describedby="run-benchmark-description" disabled={!canRun} onClick={onRun}>
            <Timer size={16} aria-hidden="true" />
            Run benchmark
          </button>
        )}
      </header>
      <div className="performance-content">
        {workload ? <p>{workload}</p> : null}
        <p>
          {scaledInputs
            ? "Input sizes increase so you can see how runtime grows."
            : "The same inputs are repeated so you can compare saved attempts on the same workload."}
          {" "}Results show the median of five measurements. Startup, input setup, and answer checks happen outside the timer.
        </p>
        {pending || canRun || samples ? null : <p>Run checks for this attempt to enable the benchmark.</p>}
        <div role="status">
          {pending === "benchmark" ? <p>{scaledInputs ? "Measuring the solution as the input doubles…" : "Measuring the solution across repeated scenarios…"}</p> : null}
          {benchmark?.notice ? <p>{benchmark.notice}</p> : null}
          {samples ? <BenchmarkResults samples={samples} kind={kind} /> : null}
        </div>
        {benchmark?.error ? <p className="benchmark-error" role="alert">{benchmark.error}</p> : null}
        {benchmark?.warning ? <p role="status">{benchmark.warning}</p> : null}
      </div>
    </section>
  );
}

export default function ExercisePerformance({ exercise, localRunner, result, savedTiming, samples, pending, hidden, onSelectAttempt, children }) {
  const timing = localRunner && pending !== "run" ? (result ? result.passed && result : savedTiming) : null;
  const executionTime = formatDuration(timing?.executionMs);
  const checkTime = formatDuration(timing?.durationMs);
  const overhead = executionTime && checkTime ? formatDuration(timing.durationMs - timing.executionMs) : null;
  const largestSample = samples?.at(-1);
  let status = "Pass the local checks to see timings for this solution.";
  if (!localRunner) status = "Open this exercise in the local app to measure performance.";
  else if (pending === "run") status = "Measuring the local check run…";
  else if (result?.status) status = "Pass the local checks to see timings for this solution.";
  else if (result?.passed === false) status = "Fix the failing checks to see timings for this solution.";
  else if (result?.passed) status = "This check run did not report timings.";

  return (
    <div id="exercise-performance" className="editor-performance-pane" hidden={hidden}>
      <div className="performance-content">
        <div role="status" className="performance-checks">
          {executionTime || checkTime ? (
            <>
              <dl className="performance-metrics">
                {checkTime ? <div><dt>Total check time</dt><dd>{checkTime}</dd></div> : null}
                {executionTime ? <div><dt>Test execution</dt><dd>{executionTime}</dd></div> : null}
                {overhead ? <div><dt>Runner overhead</dt><dd>{overhead}</dd></div> : null}
                <div>
                  <dt>Solution execution</dt>
                  {largestSample ? (
                    <>
                      <dd>{formatBenchmarkTime(largestSample.medianMs)}</dd>
                      <dd className="performance-metric-note">Median for {workloadSize(largestSample.size, exercise.benchmarkKind)}</dd>
                    </>
                  ) : (
                    <dd className="performance-metric-note">
                      {pending === "benchmark" ? "Measuring…" : exercise.canBenchmark ? "Unmeasured" : "Benchmark unavailable"}
                    </dd>
                  )}
                </div>
              </dl>
              {executionTime ? <p>Test execution starts at the test suite and includes your solution and assertions. Runner overhead includes compilation, startup, and cleanup.</p> : null}
            </>
          ) : <p>{status}</p>}
        </div>
        {result?.timingWarning ? <p role="status">{result.timingWarning}</p> : null}
      </div>
      {children}
      {localRunner && exercise.attempts.length > 0 ? (
        <div className="performance-content">
          <AttemptChart exercise={exercise} disabled={Boolean(pending)} onSelect={onSelectAttempt} />
        </div>
      ) : null}
    </div>
  );
}
