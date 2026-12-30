"use client";

import { Eye, EyeOff, Trash2 } from "lucide-react";
import dynamic from "next/dynamic";
import { useEffect, useRef, useState } from "react";
import { debugDriver } from "../../lib/debug-program.js";
import { languageNames, selectLanguage } from "../../lib/languages.js";
import CopyCodeButton from "./CopyCodeButton.jsx";
import ExerciseCodePanel from "./ExerciseCodePanel.jsx";
import ExerciseLibrary from "./ExerciseLibrary.jsx";
import ExercisePerformance, { formatDuration, SolutionBenchmark } from "./ExercisePerformance.jsx";

const CodeEditor = dynamic(() => import("./CodeEditor.jsx"), {
  ssr: false,
  loading: () => <div className="code-editor editor-loading" role="status">Loading editor…</div>,
});

async function exerciseRequest(id, options, { attempt = "", hostedCheck = false } = {}) {
  const exerciseUrl = "/api/exercises/" + encodeURIComponent(id);
  const url = exerciseUrl + (hostedCheck ? "/run" : attempt ? "?attempt=" + attempt : "");
  const response = await fetch(url, { cache: "no-store", ...options });
  let data;
  try {
    data = await response.json();
  } catch {
    if (response.status === 429) throw new Error("Check limit reached. Try again in a moment.");
    throw new Error("Could not reach the practice app.");
  }
  if (!response.ok) throw new Error(data.error ?? "The practice app returned an error.");
  return data;
}

function draftKey(id) {
  return "one-small-refactor:draft:" + id;
}

function readDraft(id, starter) {
  try {
    const draft = window.localStorage.getItem(draftKey(id));
    return { code: draft ?? starter, status: draft === null ? "ready" : "saved" };
  } catch {
    return { code: starter, status: "unavailable" };
  }
}

function PromptText({ text }) {
  return text.split(/\n\s*\n/).map((block, index) => {
    if (/^https:\/\/leetcode\.com\/problems\/[a-z0-9-]+\/?$/i.test(block)) {
      return null;
    }
    const example = block.match(/^(Example \d+)\r?\nInput: (.+)\r?\nOutput: (.+)\r?\n([\s\S]+)$/);
    if (example) {
      const [, title, input, output, explanation] = example;
      return (
        <section className="prompt-example" key={index}>
          <h3>{title}</h3>
          <dl>
            <dt>Input</dt>
            <dd><code>{input}</code></dd>
            <dt>Output</dt>
            <dd><code>{output}</code></dd>
          </dl>
          <p>{explanation.replace(/\s*\n[ \t]*/g, " ")}</p>
        </section>
      );
    }
    const preserveLines = /^(?:[ \t]{2,}|[-*] )/m.test(block);
    return <p key={index}>{preserveLines ? block : block.replace(/\s*\n[ \t]*/g, " ")}</p>;
  });
}

export default function PracticeWorkspace({
  groups, initial, initialExercise, localRunner, hostedPractice, libraryTitle = initial.topic, libraryLink,
  initialCompletedVariants = null,
}) {
  const [selected, setSelected] = useState(initial);
  const [exercise, setExercise] = useState(initialExercise);
  const [code, setCode] = useState(initialExercise.code);
  const [editorRevision, setEditorRevision] = useState(0);
  const [pending, setPending] = useState(null);
  const [cancelling, setCancelling] = useState(false);
  const [result, setResult] = useState(null);
  const [debugResult, setDebugResult] = useState(null);
  const [outputView, setOutputView] = useState("checks");
  const [drivers, setDrivers] = useState({});
  const [benchmark, setBenchmark] = useState(null);
  const [showingPerformance, setShowingPerformance] = useState(false);
  const [error, setError] = useState("");
  const [attemptNotice, setAttemptNotice] = useState("");
  const [draftStatus, setDraftStatus] = useState(hostedPractice ? "loading" : "ready");
  const [hintVisible, setHintVisible] = useState(false);
  const [libraryCollapsed, setLibraryCollapsed] = useState(false);
  const [instructionsCollapsed, setInstructionsCollapsed] = useState(false);
  const [completedVariants, setCompletedVariants] = useState(() => initialCompletedVariants && new Set(initialCompletedVariants));
  const prompt = useRef(null);
  const attemptActions = useRef(null);
  const activeRun = useRef(null);

  const dirty = code !== exercise.code;
  const unsaved = dirty && (!hostedPractice || draftStatus !== "saved");
  const archived = exercise.attempt !== exercise.latest;
  const busy = Boolean(pending) || draftStatus === "loading";
  const disabled = busy || archived;
  const savedTiming = dirty ? undefined : exercise.timings.find(({ attempt }) => attempt === exercise.attempt);
  const hasBenchmark = localRunner && exercise.canBenchmark;
  const canRunBenchmark = hasBenchmark && Boolean(savedTiming) && result?.passed !== false && !busy;
  const benchmarkSamples = pending === "benchmark" || result?.passed === false ? null : benchmark?.samples ?? savedTiming?.benchmark;
  const previousAttempts = Math.max(0, exercise.attempts.length - 1);
  const languages = Object.keys(selected.variants);
  const exerciseId = selected.variants[exercise.language];
  const savedDriver = drivers[exerciseId];
  const defaultDriver = debugDriver(selected.id, exercise.language);
  const driver = savedDriver ?? defaultDriver.code;
  const useExerciseExample = savedDriver === undefined && !defaultDriver.example;
  const initialExerciseId = initial.variants[initialExercise.language];
  const initialCode = initialExercise.code;
  const canRun = localRunner || (hostedPractice && exercise.language === "python");
  const instructionsToggleLabel = instructionsCollapsed ? "Show instructions" : "Hide instructions";

  useEffect(() => () => activeRun.current?.controller.abort(), []);

  useEffect(() => {
    if (!hostedPractice) return;
    const draft = readDraft(initialExerciseId, initialCode);
    setCode(draft.code);
    setDraftStatus(draft.status);
    setEditorRevision((revision) => revision + 1);
  }, [hostedPractice, initialExerciseId, initialCode]);

  useEffect(() => {
    if (!unsaved) return;
    function warnBeforeLeaving(event) {
      event.preventDefault();
      event.returnValue = "";
    }
    window.addEventListener("beforeunload", warnBeforeLeaving);
    return () => window.removeEventListener("beforeunload", warnBeforeLeaving);
  }, [unsaved]);

  function updateCompletion(id, completed) {
    if (!completedVariants) return;
    setCompletedVariants((current) => {
      if (current.has(id) === completed) return current;
      const next = new Set(current);
      if (completed) next.add(id);
      else next.delete(id);
      return next;
    });
  }

  function applyExercise(next, id = exerciseId) {
    setExercise(next);
    setCode(next.code);
    updateCompletion(id, next.completed);
  }

  async function openExercise(item, language = selectLanguage(item, exercise.language), attempt = "") {
    if (pending) return;
    if (unsaved && !window.confirm("Leave this attempt and discard its unsaved edits?")) return;
    setPending("open");
    setError("");
    setAttemptNotice("");

    try {
      const id = item.variants[language];
      const next = await exerciseRequest(id, undefined, { attempt });
      if (hostedPractice) {
        const draft = readDraft(id, next.code);
        setExercise(next);
        setCode(draft.code);
        setDraftStatus(draft.status);
      } else {
        applyExercise(next, id);
      }
      if (selected.id !== item.id || exercise.language !== language) {
        setShowingPerformance(false);
        setHintVisible(false);
        if (prompt.current) prompt.current.scrollTop = 0;
      }
      setSelected(item);
      setResult(null);
      setDebugResult(null);
      setOutputView("checks");
      setBenchmark(null);
      setEditorRevision((revision) => revision + 1);

      const url = new URL(window.location.href);
      url.searchParams.set("exercise", item.id);
      url.searchParams.set("language", language);
      url.searchParams.set("topic", item.topic);
      window.history.replaceState(null, "", url);
    } catch (failure) {
      setError(failure.message);
    } finally {
      setPending(null);
    }
  }

  async function submit(action) {
    const debugging = action === "debug";
    const benchmarking = action === "benchmark";
    const checking = action === "run";
    if (busy || (archived && !debugging && !checking && !benchmarking) || (!localRunner && (!checking || !canRun))) return;
    if (debugging && !useExerciseExample && !driver.trim()) return;
    if (benchmarking && !canRunBenchmark) return;
    const run = checking || benchmarking || debugging ? {
      controller: new AbortController(),
      id: localRunner ? crypto.randomUUID() : undefined,
      cancelling: false,
    } : null;
    if (run) activeRun.current = run;
    setPending(action);
    setError("");
    if (debugging) {
      setDebugResult(null);
      setOutputView("code");
    } else {
      setAttemptNotice("");
      if (action !== "save") {
        setBenchmark(null);
        if (!benchmarking) setResult(null);
      }
      if (checking) setOutputView("checks");
    }

    try {
      const hostedCheck = !localRunner;
      const attempt = archived ? exercise.attempt : undefined;
      const next = await exerciseRequest(exerciseId, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(hostedCheck ? { code } : {
          action, code, version: exercise.version, attempt, runId: run?.id,
          ...(debugging && {
            driver: useExerciseExample ? null : driver,
            preferProgram: savedDriver === undefined,
            showResult: true,
          }),
        }),
        signal: run?.controller.signal,
      }, { hostedCheck });
      if (debugging) {
        setDebugResult(next.debug);
        return;
      }
      if (benchmarking) {
        applyExercise(next.exercise);
        if (next.result?.status === "cancelled") setBenchmark({ notice: "Benchmark cancelled." });
        else if (next.result) setBenchmark({ error: next.result.output });
        else setBenchmark({ samples: next.benchmark, warning: next.timingWarning });
        return;
      }
      if (localRunner) applyExercise(next.exercise);
      if (next.result) setResult(next.result);
      if (action === "reset") setEditorRevision((revision) => revision + 1);
    } catch (failure) {
      const cancelled = run?.controller.signal.aborted;
      if (debugging) {
        setDebugResult({ passed: false, status: cancelled ? "cancelled" : undefined, output: cancelled ? "Run cancelled." : failure.message });
      } else if (cancelled) setResult({ passed: false, status: "cancelled", output: "Run cancelled." });
      else if (benchmarking) setBenchmark({ error: failure.message });
      else setError(failure.message);
    } finally {
      if (run) {
        activeRun.current = null;
        setCancelling(false);
      }
      setPending(null);
    }
  }

  async function cancelRun() {
    const run = activeRun.current;
    if (!run || run.cancelling) return;
    run.cancelling = true;
    setCancelling(true);
    if (!localRunner) {
      run.controller.abort();
      return;
    }

    try {
      await exerciseRequest(exerciseId, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ action: "cancel", runId: run.id }),
      });
    } catch (failure) {
      if (activeRun.current === run) {
        run.cancelling = false;
        setCancelling(false);
        setError(failure.message);
      }
    }
  }

  function changeCode(nextCode) {
    setCode(nextCode);
    setResult(null);
    setBenchmark(null);
    setAttemptNotice("");
    if (!hostedPractice) return;

    try {
      if (nextCode === exercise.code) {
        window.localStorage.removeItem(draftKey(exerciseId));
        setDraftStatus("ready");
      } else {
        window.localStorage.setItem(draftKey(exerciseId), nextCode);
        setDraftStatus("saved");
      }
    } catch {
      setDraftStatus("unavailable");
    }
  }

  async function deleteAttempts(deleteAll) {
    const count = deleteAll ? exercise.attempts.length : previousAttempts;
    if (pending || count < 1) return;
    const noun = count === 1 ? "attempt" : "attempts";
    const language = languageNames[exercise.language];
    const selection = deleteAll ? `all saved ${language} attempts` : `${count} previous ${language} ${noun}`;
    const outcome = deleteAll
      ? "The editor will reopen the starter code." + (dirty ? " Your unsaved draft will also be discarded." : "")
      : `Attempt ${exercise.latest} will be kept.`;
    if (!window.confirm(`Permanently delete ${selection} for this exercise? ${outcome}`)) return;

    if (attemptActions.current) {
      attemptActions.current.open = false;
      attemptActions.current.querySelector("summary").focus();
    }
    const action = deleteAll ? "delete-all" : "delete-previous";
    setPending(action);
    setError("");
    setAttemptNotice("");
    try {
      const next = await exerciseRequest(exerciseId, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ action, attempts: exercise.attempts }),
      });
      if (archived || (deleteAll && !next.warning)) {
        applyExercise(next.exercise);
        setEditorRevision((revision) => revision + 1);
        setResult(null);
        setBenchmark(null);
      } else {
        updateCompletion(exerciseId, next.exercise.completed);
        setExercise((current) => ({
          ...current,
          attempts: next.exercise.attempts,
          timings: next.exercise.timings,
          latest: next.exercise.latest,
          completed: next.exercise.completed,
        }));
      }
      if (next.warning) setError(next.warning);
      else if (deleteAll) setAttemptNotice(next.exercise.attempts.length ? "A new attempt is available" : "All attempts deleted");
      else setAttemptNotice("Previous attempts deleted");
    } catch (failure) {
      setError(failure.message);
    } finally {
      setPending(null);
    }
  }

  const showingCodeOutput = localRunner && outputView === "code";
  const shownResult = showingCodeOutput ? debugResult : result;
  const outputRunning = pending === (showingCodeOutput ? "debug" : "run");
  let outputState = "Ready";
  let outputText = showingCodeOutput ? "Run code to see the program output or returned value." : "Submit your solution to see the check results.";
  const hostedCheckTime = !localRunner && result?.passed ? formatDuration(result.durationMs) : null;
  if (outputRunning) {
    outputState = cancelling ? "Cancelling" : "Running";
    outputText = cancelling ? "Cancelling run…" : showingCodeOutput ? "Running code…" : "Running checks…";
  } else if (shownResult) {
    if (shownResult.status === "cancelled") outputState = "Cancelled";
    else if (shownResult.status === "timed-out") outputState = "Timed out";
    else if (shownResult.passed) outputState = showingCodeOutput ? "Finished" : "Passed";
    else outputState = "Failed";
    outputText = shownResult.output || (showingCodeOutput
      ? shownResult.passed ? "The program produced no output." : "The program exited with an error."
      : shownResult.passed ? "All checks passed." : "Checks failed.");
  }

  const cancelButton = (
    <button type="button" className="secondary-button" disabled={cancelling} onClick={cancelRun}>
      {cancelling ? "Cancelling…" : "Cancel run"}
    </button>
  );

  let saveStatus = [archived ? "Archived attempt" : dirty ? "Unsaved edits" : exercise.attempt ? "Saved locally" : "", attemptNotice].filter(Boolean).join(" · ");
  if (hostedPractice) {
    if (draftStatus === "saved") saveStatus = "Draft saved in this browser.";
    else if (draftStatus === "unavailable") saveStatus = "Browser storage is unavailable. Copy your draft before leaving.";
    else saveStatus = "Drafts save in this browser.";
    if (!canRun) saveStatus += " Online checks are available for Python.";
  } else if (!localRunner) {
    saveStatus = "Copy your draft before leaving. Submit and save attempts in the local app.";
  }

  return (
    <div className="app">
      <div className="workspace" data-library-collapsed={libraryCollapsed}>
        <ExerciseLibrary
          groups={groups}
          activeId={selected.id}
          title={libraryTitle}
          catalogLink={libraryLink}
          completedVariants={completedVariants}
          disabled={Boolean(pending)}
          collapsed={libraryCollapsed}
          onToggle={() => setLibraryCollapsed((collapsed) => !collapsed)}
          onSelect={(item) => {
            if (item.id !== selected.id) void openExercise(item);
          }}
        />

        <main className="main-area">
          <div className="exercise-header">
            <p className="exercise-category">{selected.topic}</p>
            <h1>{selected.number === undefined ? selected.title : `#${selected.number} ${selected.title}`}</h1>
          </div>

          {error ? <p className="error-message" role="alert">{error}</p> : null}

          <div
            className="work-panels"
            aria-busy={pending === "open"}
            data-instructions-collapsed={instructionsCollapsed}
          >
            <section className="panel prompt-panel" aria-labelledby="prompt-title">
              <div className="panel-toolbar prompt-toolbar">
                <h2 id="prompt-title" hidden={instructionsCollapsed}>Instructions</h2>
                {selected.difficulty ? (
                  <span className="difficulty" data-difficulty={selected.difficulty.toLowerCase()} hidden={instructionsCollapsed}>
                    {selected.difficulty}
                  </span>
                ) : null}
                <button
                  className="secondary-button instructions-toggle"
                  type="button"
                  aria-label={instructionsToggleLabel}
                  aria-controls="exercise-instructions"
                  aria-expanded={!instructionsCollapsed}
                  title={instructionsToggleLabel}
                  onClick={() => setInstructionsCollapsed((collapsed) => !collapsed)}
                >
                  {instructionsCollapsed ? <Eye size={16} aria-hidden="true" /> : <EyeOff size={16} aria-hidden="true" />}
                </button>
              </div>
              <div className="prompt-content" id="exercise-instructions" ref={prompt} hidden={instructionsCollapsed}>
                <div className="prompt-text"><PromptText text={exercise.prompt} /></div>
                {exercise.treeNode ? (
                  <ExerciseCodePanel key={exerciseId} kind="treeNode" source={exercise.treeNode} />
                ) : null}
                {exercise.hint ? (
                  <div className="hint-area">
                    <button
                      className="hint-button"
                      type="button"
                      aria-expanded={hintVisible}
                      aria-controls="exercise-hint"
                      onClick={() => setHintVisible((visible) => !visible)}
                    >
                      <span aria-hidden="true">{hintVisible ? "−" : "+"}</span>
                      {hintVisible ? "Hide hint" : "Show hint"}
                    </button>
                    <div id="exercise-hint" className="hint-content" hidden={!hintVisible}>
                      <PromptText text={exercise.hint} />
                    </div>
                  </div>
                ) : null}
              </div>
            </section>

            <div className="solution-panels">
              <section className="panel editor-panel" aria-labelledby="editor-title">
                <div className="panel-toolbar editor-toolbar">
                  <h2 id="editor-title">{showingPerformance ? "Performance" : exercise.sourceFile}</h2>
                  <div className="editor-options">
                    {languages.length > 1 ? (
                      <select
                        aria-label="Language"
                        value={exercise.language}
                        disabled={Boolean(pending)}
                        onChange={(event) => openExercise(selected, event.target.value)}
                      >
                        {languages.map((language) => (
                          <option key={language} value={language}>{languageNames[language]}</option>
                        ))}
                      </select>
                    ) : <span className="editor-language">{languageNames[exercise.language]}</span>}
                    {exercise.attempts.length > 0 ? (
                      <select
                        aria-label="View attempt"
                        value={exercise.attempt ?? ""}
                        disabled={Boolean(pending)}
                        onChange={(event) => openExercise(selected, exercise.language, event.target.value)}
                      >
                        {exercise.attempts.map((number) => (
                          <option key={number} value={number}>
                            {"Attempt " + number + (number === exercise.latest ? " (current)" : "")}
                          </option>
                        ))}
                      </select>
                    ) : <span className="starter-label">Starter code</span>}
                    {exercise.attempts.length > 0 ? (
                      <details className="attempt-actions" key={exerciseId} ref={attemptActions}>
                        <summary className="secondary-button attempt-actions-toggle" aria-label="Attempt deletion options" title="Attempt deletion options">
                          <Trash2 size={16} aria-hidden="true" />
                        </summary>
                        <div className="attempt-actions-menu">
                          {previousAttempts > 0 ? (
                            <button type="button" className="quiet-button" disabled={Boolean(pending)} onClick={() => deleteAttempts(false)}>
                              Delete previous attempts
                            </button>
                          ) : null}
                          <button type="button" className="quiet-button" disabled={Boolean(pending)} onClick={() => deleteAttempts(true)}>
                            Delete all attempts
                          </button>
                        </div>
                      </details>
                    ) : null}
                    <button className="secondary-button" type="button"
                      aria-expanded={showingPerformance} aria-controls="exercise-performance"
                      onClick={() => setShowingPerformance((current) => !current)}>
                      {showingPerformance ? "Back to editor" : "Performance"}
                    </button>
                    {showingPerformance ? null : <CopyCodeButton code={code} label="Copy all editor code" key={editorRevision} />}
                  </div>
                </div>

                <div hidden={showingPerformance}>
                  <CodeEditor
                    key={editorRevision}
                    exerciseId={exerciseId}
                    language={exercise.language}
                    sourceFile={exercise.sourceFile}
                    initialCode={code}
                    readOnly={disabled}
                    javaAssistance={localRunner}
                    onChange={changeCode}
                    onSave={localRunner ? () => submit("save") : undefined}
                    onRun={canRun ? () => submit("run") : undefined}
                  />
                  {localRunner && (
                    <details className="debug-inputs" key={exerciseId}>
                      <summary>Debug inputs</summary>
                      <label>
                        <span>{savedDriver === undefined
                          ? "Run code uses your program entry point when present. Edit this driver to call your solution with custom inputs."
                          : "Call your solution with your inputs and return the value you want to see."}</span>
                        <textarea
                          aria-label="Debug driver"
                          value={driver}
                          onChange={(event) => {
                            const value = event.target.value;
                            setDrivers((current) => ({ ...current, [exerciseId]: value === defaultDriver.code ? undefined : value }));
                          }}
                          disabled={busy}
                          spellCheck={false}
                        />
                      </label>
                      {savedDriver !== undefined && (
                        <button type="button" className="quiet-button" disabled={busy} onClick={() =>
                          setDrivers((current) => ({ ...current, [exerciseId]: undefined }))
                        }>Reset debug inputs</button>
                      )}
                    </details>
                  )}
                </div>
                <ExercisePerformance
                  key={exerciseId}
                  exercise={exercise}
                  localRunner={localRunner}
                  result={result}
                  savedTiming={savedTiming}
                  samples={benchmarkSamples}
                  pending={pending}
                  hidden={!showingPerformance}
                  onSelectAttempt={(attempt) => {
                    if (attempt !== exercise.attempt) void openExercise(selected, exercise.language, attempt);
                  }}
                >
                  {hasBenchmark ? (
                    <SolutionBenchmark
                      problemId={selected.id}
                      kind={exercise.benchmarkKind}
                      samples={benchmarkSamples}
                      benchmark={benchmark}
                      pending={pending}
                      canRun={canRunBenchmark}
                      onRun={() => submit("benchmark")}
                      cancelButton={pending === "benchmark" && showingPerformance ? cancelButton : null}
                    />
                  ) : null}
                </ExercisePerformance>

                <div className="editor-actions">
                  <span className="save-status" aria-live="polite">{saveStatus}</span>
                  {canRun ? (
                    <div className="action-buttons">
                      {localRunner ? (
                        <>
                          <button type="button" className="quiet-button" disabled={disabled} onClick={() => submit("reset")}>
                            {pending === "reset" ? "Starting…" : "Fresh attempt"}
                          </button>
                          <button type="button" className="secondary-button" disabled={disabled || !dirty} onClick={() => submit("save")}>
                            {pending === "save" ? "Saving…" : "Save"}
                          </button>
                        </>
                      ) : null}
                      {pending === "run" || pending === "debug" || (pending === "benchmark" && !showingPerformance) ? cancelButton : (
                        <>
                          {localRunner && !showingPerformance && (
                            <button type="button" className="secondary-button" disabled={busy || (!useExerciseExample && !driver.trim())} onClick={() => submit("debug")}>
                              Run code
                            </button>
                          )}
                          <button type="button" className="primary-button" disabled={busy} onClick={() => submit("run")}>
                            {archived && !showingPerformance ? "Measure this attempt" : "Submit"}
                          </button>
                        </>
                      )}
                    </div>
                  ) : null}
                </div>
              </section>

              <ExerciseCodePanel key={`solution-${exerciseId}`} exerciseId={exerciseId} kind="solution" />

              {canRun ? (
                <section className="panel output-panel" aria-labelledby="output-title">
                  <div className="panel-toolbar">
                    <h2 id="output-title">{localRunner ? "Output" : "Check output"}</h2>
                    {localRunner && (
                      <div className="output-switch" role="group" aria-label="Output type">
                        <button type="button" className="quiet-button" aria-pressed={showingCodeOutput} onClick={() => setOutputView("code")}>Code output</button>
                        <button type="button" className="quiet-button" aria-pressed={!showingCodeOutput} onClick={() => setOutputView("checks")}>Check output</button>
                      </div>
                    )}
                    <div className="output-summary" role="status">
                      <span className={"output-status " + outputState.toLowerCase().replace(" ", "-")}>{outputState}</span>
                      {hostedCheckTime ? <span className="output-check-time">Check time {hostedCheckTime}</span> : null}
                    </div>
                  </div>
                  <pre className={"check-output " + (shownResult || outputRunning ? "has-output" : "")}>{outputText}</pre>
                  {showingCodeOutput && debugResult?.diagnostics && (
                    <details className="debug-inputs" open={!debugResult.passed}>
                      <summary>Diagnostics</summary>
                      <pre className="check-output has-output">{debugResult.diagnostics}</pre>
                    </details>
                  )}
                </section>
              ) : null}

              <ExerciseCodePanel
                key={`checks-${exerciseId}`}
                exerciseId={exerciseId}
                kind="checks"
                failed={result?.passed === false && !result.status}
              />
            </div>
          </div>
        </main>
      </div>
    </div>
  );
}
