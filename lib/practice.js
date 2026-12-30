import { spawn } from "node:child_process";
import { createHash, randomUUID } from "node:crypto";
import { lstat, mkdtemp, readdir, readFile, rename, rm, stat, unlink, writeFile } from "node:fs/promises";
import { tmpdir } from "node:os";
import path from "node:path";
import { interviewDifficulty, topInterview150 } from "./leetcode-interview-150.js";
import { prepareDebugProgram } from "./local-debug.js";
import { programEntry } from "./program-entry.js";
import { normalizeTopic } from "./topics.js";

const tracks = {
  java: {
    root: path.resolve(process.env.JAVA_PRACTICE_ROOT ?? "practice/java"),
    sourceFile: "Solution.java",
    checkFile: "Checks.java",
    benchmarkFile: "Benchmark.java",
    interpreter: "bash",
  },
  python: {
    root: path.resolve(process.env.PYTHON_PRACTICE_ROOT ?? "practice/python"),
    sourceFile: "solution.py",
    checkFile: "checks.py",
    benchmarkFile: "benchmark.py",
    interpreter: "python3",
    catalogFile: "variants.tsv",
    sharedContent: "java",
  },
  scala: {
    root: path.resolve(process.env.SCALA_PRACTICE_ROOT ?? "practice/scala"),
    sourceFile: "Solution.scala",
    checkFile: "Checks.scala",
    interpreter: process.execPath,
    runner: "practice.mjs",
    catalogFile: "variants.tsv",
    sharedContent: "java",
    checkTimeout: 90_000,
  },
  typescript: {
    root: path.resolve(process.env.TYPESCRIPT_PRACTICE_ROOT ?? "practice/typescript"),
    sourceFile: "solution.ts",
    checkFile: "checks.cjs",
    benchmarkFile: "benchmark.cjs",
    interpreter: process.execPath,
    runner: "practice.mjs",
    catalogFile: "variants.tsv",
    sharedContent: "java",
  },
  go: {
    root: path.resolve(process.env.GO_PRACTICE_ROOT ?? "practice/go"),
    sourceFile: "solution.go",
    checkFile: "solution_test.go",
    benchmarkFile: "benchmark_test.go",
    interpreter: process.execPath,
    runner: "practice.mjs",
    catalogFile: "variants.tsv",
    sharedContent: "java",
    checkTimeout: 60_000,
  },
};
const activeExercises = new Map();
const pendingCancellations = new Set();
const runIdPattern = /^[a-f0-9]{8}-(?:[a-f0-9]{4}-){3}[a-f0-9]{12}$/;
const idPattern = /^[a-z0-9-]+$/;
const treeNodeModel = "tree/TreeNode.java";
const treeNodeSources = {
  python: { fileName: "models.py", declaration: /^class TreeNode:(?:\r?\n[ \t]+[^\r\n]*)*/m },
  typescript: { fileName: "models.ts", declaration: /^export class TreeNode \{[\s\S]*?^}/m },
  go: { fileName: "models.go", declaration: /^type TreeNode struct \{[\s\S]*?^}/m },
};

function languageForId(id) {
  const prefix = id.split("-", 1)[0];
  return Object.hasOwn(tracks, prefix) ? prefix : "java";
}

export class PracticeError extends Error {
  constructor(message, status = 400) {
    super(message);
    this.status = status;
  }
}

export function canUseLocalRunner(host) {
  return process.env.VERCEL !== "1" && /^(localhost|127\.0\.0\.1)(:\d+)?$/.test(host ?? "");
}

export function hostedPracticeEnabled() {
  return process.env.ENABLE_HOSTED_PRACTICE === "true";
}

async function optionalFile(filename) {
  try {
    return await readFile(filename, "utf8");
  } catch (error) {
    if (error.code === "ENOENT") return null;
    throw error;
  }
}

export async function getCatalog() {
  const catalogs = await Promise.all(Object.keys(tracks).map(getTrackCatalog));
  const entries = catalogs.flat();
  const problems = new Map();
  for (const { problemId, topic, title, difficulty } of entries) {
    if (title !== undefined && !problems.has(problemId)) {
      problems.set(problemId, { id: problemId, topic, title, difficulty, variants: {} });
    }
  }
  for (const { id, problemId, language } of entries) {
    const problem = problems.get(problemId);
    if (problem) problem.variants[language] = id;
  }
  return [...problems.values()];
}

export async function getLeetCodeQuestions() {
  const catalog = await getCatalog();
  const questions = await Promise.all(catalog.filter(({ variants }) => variants.java).map(async (exercise) => {
    const prompt = await optionalFile(path.join(tracks.java.root, "problems", exercise.variants.java, "prompt.txt"));
    if (!prompt || !/^https:\/\/leetcode\.com\/problems\/[a-z0-9-]+\/?\r?$/m.test(prompt)) return null;
    const number = prompt.split(/\r?\n/, 1)[0].match(/\(#(\d+)\)$/);
    return number ? { ...exercise, number: Number(number[1]) } : null;
  }));
  const byNumber = new Map(questions.filter(Boolean).map((question) => [question.number, question]));
  const difficultyOrder = { Easy: 0, Medium: 1, Hard: 2 };
  return topInterview150.flatMap(([topic, numbers]) => numbers
    .flatMap((number) => {
      const question = byNumber.get(number);
      return question ? [{ ...question, topic, difficulty: interviewDifficulty(number) }] : [];
    })
    .sort((a, b) => difficultyOrder[a.difficulty] - difficultyOrder[b.difficulty]));
}

export async function getQuestionProgress(questions) {
  const folders = await Promise.all(Object.values(tracks).map((track) =>
    attemptDirectories(path.join(track.root, "attempts"))));
  const variantsWithAttempts = new Set(folders.flat().map(({ name }) => name));
  const progress = await Promise.all(questions.map(async ({ id, variants }) => {
    const summaries = await Promise.all(Object.entries(variants)
      .filter(([, variant]) => variantsWithAttempts.has(variant))
      .map(async ([language, variant]) => {
        const track = tracks[language];
        const attempts = await attemptNumbers(track, variant);
        const results = await Promise.all(attempts.map((attempt) => readAttemptResult(track, variant, attempt)));
        return { variant, attempts: attempts.length, completed: results.some(Boolean) };
      }));
    return [id, {
      attempts: summaries.reduce((total, summary) => total + summary.attempts, 0),
      completed: summaries.some(({ completed }) => completed),
      completedVariants: summaries.filter(({ completed }) => completed).map(({ variant }) => variant),
    }];
  }));
  return Object.fromEntries(progress);
}

async function catalogRows(track) {
  const catalog = await readFile(path.join(track.root, track.catalogFile ?? "curriculum.tsv"), "utf8");
  return catalog.trim().split(/\r?\n/).map((line) => line.split("\t"));
}

async function getSharedId(track, id) {
  const row = (await catalogRows(track)).find((entry) => entry.length === 2 && entry[0] === id);
  return row && idPattern.test(row[1]) ? row[1] : null;
}

async function getTrackCatalog(language) {
  const track = tracks[language];
  const problemsRoot = path.join(track.root, "problems");
  const [curriculum, folders] = await Promise.all([
    catalogRows(track),
    readdir(problemsRoot, { withFileTypes: true }),
  ]);

  const available = new Set(
    folders.filter((folder) => folder.isDirectory() && idPattern.test(folder.name) && languageForId(folder.name) === language)
      .map((folder) => folder.name),
  );
  const exercises = [];

  for (const row of curriculum) {
    if (row.length === 2) {
      const [id, problemId] = row;
      if (available.delete(id)) exercises.push({ id, problemId, language });
    } else {
      const [topic, difficulty, id, title] = row;
      if (available.delete(id)) exercises.push({ id, problemId: id, topic: normalizeTopic(topic), title, difficulty, language });
    }
  }

  const additional = await Promise.all(Array.from(available).sort().map(async (id) => {
    const prompt = await optionalFile(path.join(problemsRoot, id, "prompt.txt"));
    if (prompt === null) return null;
    return { id, problemId: id, title: prompt.split(/\r?\n/, 1)[0], topic: "Additional problems", difficulty: "", language };
  }));

  return exercises.concat(additional.filter(Boolean));
}

async function attemptDirectories(folder) {
  try {
    const entries = await readdir(folder, { withFileTypes: true });
    return entries.filter((entry) => entry.isDirectory());
  } catch (error) {
    if (error.code === "ENOENT") return [];
    throw error;
  }
}

async function attemptNumbers(track, id) {
  const entries = await attemptDirectories(path.join(track.root, "attempts", id));
  const numbers = entries
    .filter((entry) => /^[1-9][0-9]*$/.test(entry.name))
    .map((entry) => Number(entry.name))
    .filter(Number.isSafeInteger);
  const complete = await Promise.all(numbers.map(async (number) => {
    try {
      return (await stat(solutionPath(track, id, number))).isFile() ? number : null;
    } catch (error) {
      if (error.code === "ENOENT" || error.code === "ENOTDIR") return null;
      throw error;
    }
  }));
  return complete.filter((number) => number !== null).sort((left, right) => right - left);
}

function solutionPath(track, id, attempt) {
  return path.join(track.root, "attempts", id, String(attempt), track.sourceFile);
}

function timingPath(track, id, attempt) {
  return path.join(path.dirname(solutionPath(track, id, attempt)), "timing.json");
}

function attemptVersion(attempt, code) {
  return createHash("sha256").update(JSON.stringify([attempt, code])).digest("hex");
}

async function readAttemptResult(track, id, attempt) {
  try {
    const raw = await optionalFile(timingPath(track, id, attempt));
    if (raw === null) return null;
    const result = JSON.parse(raw);
    // Legacy records were written only after a successful check with timing.
    if (result?.passed !== true && !(Number.isFinite(result?.executionMs) && result.executionMs >= 0)) return null;
    const code = await optionalFile(solutionPath(track, id, attempt));
    return code !== null && result.version === attemptVersion(attempt, code) ? result : null;
  } catch (error) {
    if (!(error instanceof SyntaxError)) console.error(error);
    return null;
  }
}

function attemptTiming(timing, attempt, benchmarkKind) {
  if (!Number.isFinite(timing?.executionMs) || timing.executionMs < 0) return null;
  return {
    attempt,
    executionMs: timing.executionMs,
    durationMs: Number.isFinite(timing.durationMs) && timing.durationMs >= timing.executionMs ? timing.durationMs : undefined,
    benchmark: (timing.benchmarkKind ?? "input") === benchmarkKind && validBenchmarkSamples(timing.benchmark)
      ? timing.benchmark : undefined,
  };
}

export async function getExerciseModel(id) {
  if (!idPattern.test(id) || languageForId(id) !== "java") throw new PracticeError("Exercise not found.", 404);
  const { root, sourceFile } = tracks.java;
  const folder = path.join(root, "problems", id);
  const model = (await optionalFile(path.join(folder, "model.txt")))?.trim();
  if (!model) {
    if (await optionalFile(path.join(folder, sourceFile)) === null) {
      throw new PracticeError("Exercise not found.", 404);
    }
    return null;
  }
  if (!/^[a-z-]+\/[A-Za-z]+\.java$/.test(model)) {
    throw new PracticeError("Exercise Java model is invalid.", 500);
  }
  return path.join(root, "support", model);
}

async function getTreeNodeDefinition(language) {
  const source = treeNodeSources[language];
  if (!source) {
    // Scala uses the same Java class as the Java exercises.
    const code = await optionalFile(path.join(tracks.java.root, "support", treeNodeModel));
    return code === null ? null : { fileName: "TreeNode.java", language: "java", code: code.trimEnd() };
  }

  const models = await optionalFile(path.join(tracks[language].root, "support", source.fileName));
  const code = models?.match(source.declaration)?.[0];
  return code ? { fileName: source.fileName, language, code } : null;
}

async function getBenchmarkKind(language, id, folder) {
  let track = tracks[language];
  if (language === "scala") {
    const sharedId = await getSharedId(tracks.scala, id);
    if (!sharedId) return (await optionalFile(path.join(folder, "Benchmark.scala"))) === null ? null : "checks";
    track = tracks.java;
    folder = path.join(track.root, "problems", sharedId);
  }
  if (await optionalFile(path.join(folder, track.benchmarkFile)) !== null) return "input";
  return (await optionalFile(path.join(folder, track.checkFile))) === null ? null : "checks";
}

export async function getExercise(id, requestedAttempt = null, { includeAttempts = true } = {}) {
  if (!idPattern.test(id)) throw new PracticeError("Exercise not found.", 404);
  const language = languageForId(id);
  const track = tracks[language];
  const { sourceFile } = track;
  const folder = path.join(track.root, "problems", id);
  const [content, starter, attempts, benchmarkKind] = await Promise.all([
    exerciseText(track, id),
    optionalFile(path.join(folder, sourceFile)),
    includeAttempts ? attemptNumbers(track, id) : [],
    getBenchmarkKind(language, id, folder),
  ]);
  const [prompt, hint, model] = content;
  if (prompt === null || starter === null) throw new PracticeError("Exercise not found.", 404);
  if (requestedAttempt !== null && !attempts.includes(requestedAttempt)) {
    throw new PracticeError("That attempt could not be found.", 404);
  }

  const latest = attempts[0] ?? null;
  const attempt = requestedAttempt ?? latest;
  const [code, treeNode, results] = await Promise.all([
    attempt === null ? starter : optionalFile(solutionPath(track, id, attempt)),
    model?.trim() === treeNodeModel ? getTreeNodeDefinition(language) : null,
    Promise.all(attempts.map((number) => readAttemptResult(track, id, number))),
  ]);
  if (code === null) throw new PracticeError(`The attempt is missing its ${sourceFile} file.`, 409);

  return {
    language,
    sourceFile,
    prompt: prompt.replace(/^[^\n]*\n\s*/, "").trimEnd(),
    hint: hint?.trim() ?? "",
    treeNode,
    canBenchmark: Boolean(benchmarkKind),
    benchmarkKind,
    code,
    attempt,
    attempts,
    timings: results.map((result, index) => attemptTiming(result, attempts[index], benchmarkKind)).filter(Boolean),
    completed: results.some(Boolean),
    latest,
    version: attemptVersion(attempt, code),
  };
}

export async function getReferenceSolution(id) {
  if (!idPattern.test(id)) throw new PracticeError("Exercise not found.", 404);
  const language = languageForId(id);
  const track = tracks[language];
  const local = await optionalFile(path.join(track.root, "problems", id, "reference", track.sourceFile));
  if (local !== null) return { language, code: local.trimEnd() };

  const sharedId = language === "java" ? id : await getSharedId(track, id);
  if (sharedId) {
    const python = tracks.python;
    const variant = (await catalogRows(python)).find((row) => row.length === 2 && row[1] === sharedId)?.[0];
    if (variant && idPattern.test(variant)) {
      const code = await optionalFile(path.join(python.root, "problems", variant, "reference", python.sourceFile));
      if (code !== null) return { language: "python", code: code.trimEnd() };
    }
  }
  throw new PracticeError("No reference solution is available for this exercise.", 404);
}

export async function getExerciseChecks(id) {
  if (!idPattern.test(id)) throw new PracticeError("Exercise not found.", 404);
  const language = languageForId(id);
  const sharedId = language === "scala" ? await getSharedId(tracks.scala, id) : null;
  const testLanguage = sharedId ? "java" : language;
  const track = tracks[testLanguage];
  const code = await optionalFile(path.join(track.root, "problems", sharedId ?? id, track.checkFile));
  if (code === null) throw new PracticeError("No test cases are available for this exercise.", 404);

  return {
    fileName: track.checkFile,
    language: testLanguage === "typescript" ? "javascript" : testLanguage,
    code,
  };
}

export async function getPythonCheckFiles(id, code) {
  if (!idPattern.test(id) || languageForId(id) !== "python") {
    throw new PracticeError("Hosted checks are available for Python exercises.", 404);
  }

  const { root, sourceFile, checkFile } = tracks.python;
  const [exercise, checks] = await Promise.all([
    getExercise(id, null, { includeAttempts: false }),
    getExerciseChecks(id),
  ]);
  const support = await readdir(path.join(root, "support"), { withFileTypes: true });
  const paths = ["practice", ...support.filter((file) => file.isFile() && file.name.endsWith(".py"))
    .map((file) => "support/" + file.name)];
  const runnerFiles = await Promise.all(paths.map(async (filename) => ({
    path: filename,
    content: await readFile(path.join(root, filename)),
  })));

  return [
    ...runnerFiles,
    { path: `problems/${id}/${sourceFile}`, content: exercise.code },
    { path: `problems/${id}/${checkFile}`, content: checks.code },
    { path: `attempts/${id}/1/${sourceFile}`, content: code },
  ];
}

async function exerciseText(track, id) {
  const names = ["prompt.txt", "hint.txt", "model.txt"];
  const local = await Promise.all(names.map((name) => optionalFile(path.join(track.root, "problems", id, name))));
  if (!track.sharedContent || local.every((text) => text !== null)) return local;

  const sharedId = await getSharedId(track, id);
  if (!sharedId) return local;

  const sharedTrack = tracks[track.sharedContent];
  return Promise.all(names.map((name, index) => local[index] ?? optionalFile(path.join(sharedTrack.root, "problems", sharedId, name))));
}

function runPractice(track, command, id, attempt, { timingFile = "", benchmarkFile = "", exampleSource = "", signal } = {}) {
  const args = [path.join(track.root, track.runner ?? "practice"), command, id];
  if (attempt !== undefined) args.push(String(attempt));
  const timeoutMs = ["check", "benchmark", "example"].includes(command) ? track.checkTimeout ?? 20_000 : 20_000;
  return runLocalProcess(track.interpreter, args, {
    cwd: track.root,
    env: {
      ...process.env,
      JAVA_PRACTICE_ROOT: tracks.java.root,
      TERM_PROGRAM: "",
      OSR_CHECK_TIMING_FILE: timingFile,
      OSR_BENCHMARK_FILE: benchmarkFile,
      OSR_EXAMPLE_SOURCE: exampleSource,
    },
    signal,
    timeoutMs,
    measure: command === "check",
    raw: Boolean(exampleSource),
    separateStderr: Boolean(exampleSource),
  });
}

function runLocalProcess(program, args, {
  cwd, env, signal, timeoutMs, measure = false, raw = false, outputLimit = 100_000, separateStderr = false,
}) {
  if (signal?.aborted) return Promise.resolve({ passed: false, status: "cancelled", output: "Run cancelled." });
  return new Promise((resolve, reject) => {
    const startedAt = performance.now();
    const child = spawn(program, args, {
      cwd,
      env,
      detached: true,
      stdio: ["ignore", "pipe", "pipe"],
    });

    let output = "";
    let diagnostics = "";
    let reason = "";
    let status;
    let killTimer;

    function signalGroup(signal) {
      if (child.pid === undefined) return;
      try {
        process.kill(-child.pid, signal);
      } catch (error) {
        if (error.code !== "ESRCH") throw error;
      }
    }

    function stop(message, outcome) {
      if (reason) return;
      reason = message;
      status = outcome;
      signalGroup("SIGTERM");
      killTimer = setTimeout(() => signalGroup("SIGKILL"), 500);
    }

    const timeout = setTimeout(() => stop(`The runner timed out after ${Math.ceil(timeoutMs / 1000)} seconds. Check your solution for an infinite loop.`, "timed-out"), timeoutMs);
    const cancel = () => stop("Run cancelled.", "cancelled");
    signal?.addEventListener("abort", cancel, { once: true });
    function append(chunk, isStderr = false) {
      const remaining = outputLimit - output.length - diagnostics.length;
      if (remaining > 0) {
        if (separateStderr && isStderr) diagnostics += chunk.slice(0, remaining);
        else output += chunk.slice(0, remaining);
      }
      if (chunk.length > remaining) stop("The runner exceeded the output limit.");
    }

    child.stdout.setEncoding("utf8").on("data", append);
    child.stderr.setEncoding("utf8").on("data", (chunk) => append(chunk, true));
    child.on("error", (error) => {
      if (error.code === "ENOENT") {
        reject(new PracticeError(`The local runner could not find ${program}.`, 503));
      } else {
        reject(error);
      }
    });
    child.on("close", (code) => {
      signal?.removeEventListener("abort", cancel);
      clearTimeout(timeout);
      clearTimeout(killTimer);
      if (reason) signalGroup("SIGKILL");
      const passed = code === 0 && !reason;
      const text = raw && !reason ? output : [output.trimEnd(), reason].filter(Boolean).join("\n");
      resolve({
        passed,
        status,
        output: text,
        ...(diagnostics && { diagnostics }),
        durationMs: passed && measure ? performance.now() - startedAt : undefined,
      });
    });
  });
}

async function runLocalCode(track, language, id, { code, driver, preferProgram, showResult, signal }) {
  const starter = path.join(track.root, "problems", id, track.sourceFile);
  if (await optionalFile(starter) === null) throw new PracticeError("Exercise not found.", 404);
  const entryPoint = driver === null || preferProgram ? programEntry(language, code) : null;
  const scratch = await mkdtemp(path.join(tmpdir(), "onesmallrefactor-debug-"));
  try {
    if (driver === null && !entryPoint) {
      const exampleSource = path.join(scratch, track.sourceFile);
      await writeFile(exampleSource, code);
      return await runPractice(track, "example", id, undefined, { exampleSource, signal });
    }
    const modelId = language === "java" ? id : language === "scala" ? await getSharedId(track, id) : null;
    const commands = await prepareDebugProgram(language, {
      scratch,
      code,
      driver,
      showResult,
      program: entryPoint,
      sourceFile: track.sourceFile,
      support: path.join(track.root, "support"),
      model: modelId ? await getExerciseModel(modelId) : null,
    });
    const deadline = performance.now() + (track.checkTimeout ?? 20_000);
    let output = "";
    let diagnostics = "";
    for (const [program, args, overrides] of commands) {
      const result = await runLocalProcess(program, args, {
        cwd: scratch,
        env: { ...process.env, ...overrides },
        signal,
        timeoutMs: Math.max(1, deadline - performance.now()),
        raw: true,
        outputLimit: 100_000 - output.length - diagnostics.length,
        separateStderr: showResult || Boolean(entryPoint),
      });
      output += result.output;
      diagnostics += result.diagnostics ?? "";
      if (!result.passed) return { ...result, output, diagnostics };
    }
    return { passed: true, output, diagnostics };
  } finally {
    await rm(scratch, { recursive: true, force: true });
  }
}

async function runLocalChecks(track, id, attempt, signal) {
  const scratch = await mkdtemp(path.join(tmpdir(), "onesmallrefactor-timing-"));
  const timingFile = path.join(scratch, "execution-ns");
  try {
    const result = await runPractice(track, "check", id, attempt, { timingFile, signal });
    if (!result.passed) return result;

    const elapsed = (await optionalFile(timingFile))?.trim();
    if (/^[0-9]{1,16}$/.test(elapsed ?? "")) {
      result.executionMs = Number(elapsed) / 1_000_000;
    }
    return result;
  } finally {
    await rm(scratch, { recursive: true, force: true });
  }
}

function validBenchmarkSamples(samples) {
  return Array.isArray(samples) && samples.length >= 2 && samples.length <= 10
    && samples.every((sample, index) => Number.isSafeInteger(sample?.size)
      && sample.size > (samples[index - 1]?.size ?? 0) && Number.isFinite(sample.medianMs) && sample.medianMs >= 0);
}

async function runBenchmark(track, id, attempt, signal) {
  const scratch = await mkdtemp(path.join(tmpdir(), "onesmallrefactor-benchmark-"));
  const benchmarkFile = path.join(scratch, "results.json");
  try {
    const result = await runPractice(track, "benchmark", id, attempt, { benchmarkFile, signal });
    if (result.status) return { result };
    if (!result.passed) throw new PracticeError(result.output || "The benchmark did not finish.", 422);

    const raw = await optionalFile(benchmarkFile);
    let samples;
    try {
      samples = JSON.parse(raw);
    } catch {
      throw new PracticeError("The benchmark returned unreadable measurements.", 422);
    }
    if (!validBenchmarkSamples(samples)) {
      throw new PracticeError("The benchmark did not return valid measurements.", 422);
    }
    return { benchmark: samples };
  } finally {
    await rm(scratch, { recursive: true, force: true });
  }
}

async function runSetup(track, command, id) {
  const result = await runPractice(track, command, id);
  if (!result.passed) throw new PracticeError(result.output || "Could not open the attempt.", 500);
}

async function writeLocalFile(destination, content) {
  const temporary = path.join(path.dirname(destination), "." + randomUUID() + ".tmp");
  try {
    await writeFile(temporary, content, { flag: "wx" });
    await rename(temporary, destination);
  } finally {
    await unlink(temporary).catch((error) => {
      if (error.code !== "ENOENT") throw error;
    });
  }
}

async function saveAttemptResult(track, id, attempt, code, timing, benchmarkKind) {
  const previous = attemptTiming(await readAttemptResult(track, id, attempt), attempt, benchmarkKind);
  const { executionMs = previous?.executionMs, durationMs = previous?.durationMs, benchmark = previous?.benchmark } = timing;
  try {
    await writeLocalFile(timingPath(track, id, attempt), JSON.stringify({
      version: attemptVersion(attempt, code), passed: true, executionMs, durationMs, benchmark, benchmarkKind: benchmark && benchmarkKind,
    }));
  } catch (error) {
    console.error(error);
    return "The result could not be saved to the attempt history.";
  }
}

export async function updateExercise(id, payload, requestSignal) {
  const { action, version, code, driver, preferProgram, showResult, attempts, attempt, runId } = payload ?? {};
  if (action === "cancel") {
    if (!idPattern.test(id) || typeof runId !== "string" || !runIdPattern.test(runId)) throw new PracticeError("Invalid run ID.");
    const active = activeExercises.get(id);
    if (active?.runId === runId) {
      active.controller.abort();
    } else if (pendingCancellations.size < 256) {
      // A cancel request can arrive before its run request has been read.
      const key = `${id}:${runId}`;
      pendingCancellations.add(key);
      setTimeout(() => pendingCancellations.delete(key), 5_000).unref();
    }
    return {};
  }
  if (!idPattern.test(id)) throw new PracticeError("Exercise not found.", 404);
  const debugging = action === "debug";
  const executing = debugging || action === "run" || action === "benchmark";
  const measuringSavedAttempt = !debugging && executing && attempt !== undefined;
  const deleteAll = action === "delete-all";
  const deleting = deleteAll || action === "delete-previous";
  const valid = deleting
    ? Array.isArray(attempts)
    : typeof code === "string" && (debugging
      ? driver === null || (typeof driver === "string" && driver.trim() !== "")
      : ["save", "run", "reset", "benchmark"].includes(action) && typeof version === "string");
  if (!valid || (measuringSavedAttempt && (!Number.isSafeInteger(attempt) || attempt < 1))) {
    throw new PracticeError("Invalid attempt request.");
  }
  if (runId !== undefined && (!executing || typeof runId !== "string" || !runIdPattern.test(runId))) {
    throw new PracticeError("Invalid run ID.");
  }
  const language = languageForId(id);
  const track = tracks[language];
  if (!deleting && Buffer.byteLength(code, "utf8") > 128_000) throw new PracticeError(`${track.sourceFile} is too large.`, 413);
  if (debugging && typeof driver === "string" && Buffer.byteLength(driver, "utf8") > 32_000) {
    throw new PracticeError("The debug driver is too large.", 413);
  }
  if (activeExercises.has(id)) throw new PracticeError("An action is already running for this exercise.", 409);

  const controller = executing ? new AbortController() : null;
  const signal = controller && (requestSignal ? AbortSignal.any([controller.signal, requestSignal]) : controller.signal);
  activeExercises.set(id, { runId, controller });
  if (runId && pendingCancellations.delete(`${id}:${runId}`)) controller.abort();
  try {
    if (debugging) {
      const debug = await runLocalCode(track, language, id, { code, driver, preferProgram: preferProgram === true, showResult: showResult === true, signal });
      return { debug };
    }
    let current = await getExercise(id, measuringSavedAttempt ? attempt : null);
    if (deleting) return await deleteAttempts(track, id, current, attempts, deleteAll);

    if (version !== current.version) {
      throw new PracticeError("The saved attempt changed. Copy any unsaved edits and reload to see the latest version.", 409);
    }
    if (measuringSavedAttempt && code !== current.code) {
      throw new PracticeError("Select the saved attempt again before measuring it.", 409);
    }
    if (action === "benchmark") {
      if (!current.canBenchmark) throw new PracticeError("There is no benchmark for this exercise in this language.", 404);
      if (code !== current.code || !current.timings.some(({ attempt: measured }) => measured === current.attempt)) {
        throw new PracticeError("Run checks on this version before benchmarking it.", 409);
      }
      const { benchmark, result } = await runBenchmark(track, id, current.attempt, signal);
      if (result) return { exercise: current, result };
      if (await optionalFile(solutionPath(track, id, current.attempt)) !== code) {
        throw new PracticeError("The saved attempt changed while the benchmark was running. Reload it before benchmarking again.", 409);
      }
      const timingWarning = await saveAttemptResult(track, id, current.attempt, code, { benchmark }, current.benchmarkKind);
      return { exercise: await getExercise(id, current.attempt), benchmark, timingWarning };
    }
    if (current.attempt === null) {
      await runSetup(track, "start", id);
      current = await getExercise(id);
      if (action === "reset" && code === current.code) return { exercise: current };
    }
    const source = solutionPath(track, id, current.attempt);
    if (code !== current.code) await writeLocalFile(source, code);
    if (action === "reset") await runSetup(track, "retry", id);

    const result = action === "run" ? await runLocalChecks(track, id, current.attempt, signal) : null;
    if (result) {
      if (await optionalFile(source) !== code) {
        throw new PracticeError("The saved attempt changed while checks were running. Reload it before measuring again.", 409);
      }
      if (result.passed) {
        result.timingWarning = await saveAttemptResult(track, id, current.attempt, code, result, current.benchmarkKind);
      }
    }
    return { exercise: await getExercise(id, action === "reset" ? null : current.attempt), result };
  } finally {
    activeExercises.delete(id);
  }
}

async function deleteAttempts(track, id, current, expectedAttempts, deleteAll) {
  const attempts = current.attempts;
  if (attempts.length !== expectedAttempts.length || attempts.some((number, index) => number !== expectedAttempts[index])) {
    throw new PracticeError("Attempt history changed. Reload the exercise before deleting attempts.", 409);
  }
  const targets = attempts.slice(deleteAll ? 0 : 1).reverse();
  if (!targets.length) return { exercise: current };

  const attemptsRoot = path.join(track.root, "attempts");
  const folder = path.join(attemptsRoot, id);
  const directories = await Promise.all([lstat(attemptsRoot), lstat(folder)]);
  if (directories.some((entry) => !entry.isDirectory())) {
    throw new PracticeError("The attempt history must be stored in a local exercise directory.", 409);
  }

  let warning;
  for (const attempt of targets) {
    try {
      await rm(path.join(folder, String(attempt)), { recursive: true, force: true });
    } catch (error) {
      console.error(error);
      warning = "Some attempts could not be deleted.";
      break;
    }
  }
  return { exercise: await getExercise(id, deleteAll ? null : current.latest), warning };
}
