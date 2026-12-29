import { spawnSync } from "node:child_process";
import { constants } from "node:fs";
import { access, copyFile, mkdir, mkdtemp, readFile, rm, stat } from "node:fs/promises";
import os from "node:os";
import path from "node:path";
import { fileURLToPath } from "node:url";
import { runVariant } from "../support/variant-runner.mjs";

const root = fileURLToPath(new URL(".", import.meta.url));
const javaHome = process.env.SCALA_JAVA_HOME ? path.resolve(process.env.SCALA_JAVA_HOME) : null;
const extension = process.platform === "win32" ? ".exe" : "";
const java = javaHome ? path.join(javaHome, "bin", `java${extension}`) : "java";
const javac = javaHome ? path.join(javaHome, "bin", `javac${extension}`) : "javac";

function scalaCli(command, sources, args, options) {
  const jvm = javaHome ? ["--java-home", javaHome] : ["--jvm", "system"];
  const result = spawnSync(process.env.SCALA_CLI || "scala-cli", [
    command, ...sources, "--server=false", "--scala", "3.3.6", ...jvm, "--color", "never", ...args,
  ], { ...options, env: javaHome ? { ...process.env, JAVA_HOME: javaHome } : process.env });
  if (result.error?.code === "ENOENT") throw new Error("Install Scala CLI and put scala-cli on your PATH, or set SCALA_CLI to its executable path.");
  if (result.error) throw result.error;
  return result;
}

async function check({ command, source, problem, sharedRoot, sharedProblem }) {
  if (javaHome) {
    await Promise.all([access(java, constants.X_OK), access(javac, constants.X_OK)]).catch(() => {
      throw new Error("SCALA_JAVA_HOME must point to a JDK installation with java and javac in its bin directory.");
    });
  }
  const example = command === "example";
  const scratch = await mkdtemp(path.join(example ? path.dirname(source) : os.tmpdir(), "onesmallrefactor-scala-"));
  try {
    const solutionFile = path.basename(source);
    const benchmarking = command === "benchmark";
    const timed = command === "check" && Boolean(process.env.OSR_CHECK_TIMING_FILE);
    if (!sharedProblem) {
      const main = benchmarking || example ? "Benchmark" : timed ? "TimedChecks" : "Checks";
      const entry = benchmarking || example ? "Benchmark.scala" : "Checks.scala";
      await Promise.all([
        copyFile(source, path.join(scratch, solutionFile)),
        copyFile(path.join(problem, entry), path.join(scratch, entry)),
      ]);
      const sources = [solutionFile, entry];
      if (benchmarking || example) {
        sources.push("BenchmarkSupport.scala");
        const supportFile = example ? "ExampleSupport.scala" : "BenchmarkSupport.scala";
        await copyFile(path.join(root, "support", supportFile), path.join(scratch, "BenchmarkSupport.scala"));
      }
      if (timed) {
        sources.push("TimedChecks.scala");
        await copyFile(path.join(root, "support", "TimedChecks.scala"), path.join(scratch, "TimedChecks.scala"));
      }
      const result = scalaCli("run", sources, ["--main-class", main], { cwd: scratch, stdio: "inherit" });
      return result.status ?? 1;
    }

    const support = path.join(sharedRoot, "support");
    const fixture = path.join(sharedProblem, "Benchmark.java");
    const dedicated = benchmarking && await stat(fixture).then((file) => file.isFile(), (error) => {
      if (error.code === "ENOENT") return false;
      throw error;
    });
    const main = example ? "ExampleSupport" : dedicated ? "Benchmark" : benchmarking ? "BenchmarkSupport" : timed ? "TimedChecks" : "Checks";
    const files = [source, dedicated ? fixture : path.join(sharedProblem, "Checks.java"), path.join(support, "PracticeChecks.java")];
    if (benchmarking) files.push(path.join(support, "BenchmarkSupport.java"));
    if (example) files.push(path.join(support, "ExampleSupport.java"));
    if (timed) files.push(path.join(support, "TimedChecks.java"));
    const model = await readFile(path.join(sharedProblem, "model.txt"), "utf8").catch((error) => {
      if (error.code === "ENOENT") return "";
      throw error;
    });
    let modelFile;
    if (model.trim()) {
      const entry = model.trim();
      if (!/^[a-z-]+\/[A-Za-z]+\.java$/.test(entry)) throw new Error("The exercise model is invalid.");
      modelFile = path.basename(entry);
      files.push(path.join(support, entry));
      if (["list", "tree"].includes(path.dirname(entry))) files.push(path.join(support, path.dirname(entry), "ModelChecks.java"));
    }
    await Promise.all(files.map((file) => copyFile(file, path.join(scratch, path.basename(file)))));

    const sources = modelFile ? [solutionFile, modelFile] : [solutionFile];
    const compile = scalaCli("compile", sources, ["--print-class-path"], { cwd: scratch, stdio: ["ignore", "pipe", "inherit"], encoding: "utf8" });
    if (compile.status !== 0) {
      if (compile.stdout) process.stdout.write(compile.stdout);
      return compile.status ?? 1;
    }

    const classpath = compile.stdout.trim().split(/\r?\n/).at(-1);
    if (!classpath) throw new Error("Scala CLI did not return a classpath.");
    const classes = path.join(scratch, "checks");
    await mkdir(classes);
    const javaFiles = files.filter((file) => file.endsWith(".java")).map((file) => path.basename(file));
    if (example || (benchmarking && !dedicated)) {
      const transformed = path.join(classes, "Checks.java");
      const generated = spawnSync(java, [path.join(support, "BenchmarkChecks.java"), ...(example ? ["--example"] : []),
        "Checks.java", transformed, classpath,
        ...javaFiles.filter((file) => !["Checks.java", "BenchmarkSupport.java", "ExampleSupport.java"].includes(file))], { cwd: scratch, stdio: "inherit" });
      if (generated.error) throw generated.error;
      if (generated.status !== 0) return generated.status ?? 1;
      javaFiles[javaFiles.indexOf("Checks.java")] = transformed;
    }
    const compileChecks = spawnSync(javac, ["--release", "21", "-cp", classpath, "-d", classes, ...javaFiles], { cwd: scratch, stdio: "inherit" });
    if (compileChecks.error) throw compileChecks.error;
    if (compileChecks.status !== 0) return compileChecks.status ?? 1;

    const result = spawnSync(java, ["-cp", `${classes}${path.delimiter}${classpath}`, main], { cwd: scratch, stdio: "inherit" });
    if (result.error) throw result.error;
    if (result.status === 0 && command === "check") console.log("All local Scala checks passed.");
    return result.status ?? 1;
  } finally {
    await rm(scratch, { recursive: true, force: true });
  }
}

try {
  process.exitCode = await runVariant({ root, sourceFile: "Solution.scala", check });
} catch (error) {
  console.error(error.message);
  process.exitCode = 1;
}
