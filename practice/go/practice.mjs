import { spawnSync } from "node:child_process";
import { copyFile, mkdtemp, rm, stat, writeFile } from "node:fs/promises";
import os from "node:os";
import path from "node:path";
import { fileURLToPath } from "node:url";
import { runVariant } from "../support/variant-runner.mjs";

const root = fileURLToPath(new URL(".", import.meta.url));

async function check({ command, source, problem }) {
  const example = command === "example";
  const scratch = await mkdtemp(path.join(example ? path.dirname(source) : os.tmpdir(), "onesmallrefactor-go-"));
  try {
    const benchmarking = command === "benchmark";
    const fixture = path.join(problem, "benchmark_test.go");
    const dedicated = benchmarking && await stat(fixture).then((file) => file.isFile(), (error) => {
      if (error.code === "ENOENT") return false;
      throw error;
    });
    const support = ["go.mod", "models.go"];
    if (benchmarking) {
      support.push("benchmark_support_test.go");
      if (!dedicated) support.push("benchmark_checks_test.go", "checks_test.go");
    } else {
      support.push("checks_test.go");
      if (example) support.push("example_support_test.go");
      if (process.env.OSR_CHECK_TIMING_FILE) support.push("timed_checks_test.go");
    }
    const checkFile = dedicated ? "benchmark_test.go" : "solution_test.go";
    await Promise.all([
      copyFile(source, path.join(scratch, "solution.go")),
      copyFile(path.join(problem, checkFile), path.join(scratch, checkFile)),
      ...support.map((file) => copyFile(path.join(root, "support", file), path.join(scratch, file))),
    ]);

    const env = { ...process.env, GOWORK: "off", GOTOOLCHAIN: "local" };
    if (example || (benchmarking && !dedicated)) {
      const instrumented = spawnSync("go", ["run", path.join(root, "support", "benchmark-instrument", "main.go"), "--",
        ...(example ? ["--example"] : []), source],
        { cwd: scratch, env, stdio: ["ignore", "pipe", "inherit"] });
      if (instrumented.error) throw instrumented.error;
      if (instrumented.status !== 0) return instrumented.status ?? 1;
      await writeFile(path.join(scratch, "solution.go"), instrumented.stdout);
    }
    if (example) {
      // The standalone test binary supplies the inputs without go test's result summary.
      const compiled = spawnSync("go", ["test", "-c", "-o", "example"], { cwd: scratch, env, stdio: "inherit" });
      if (compiled.error) throw compiled.error;
      if (compiled.status !== 0) return compiled.status ?? 1;
      const result = spawnSync(path.join(scratch, "example"), [], { cwd: scratch, env, stdio: "inherit" });
      if (result.error) throw result.error;
      return result.status ?? 1;
    }
    const verbose = !benchmarking || dedicated || !env.OSR_BENCHMARK_FILE;
    const result = spawnSync("go", ["test", "-count=1", ...(verbose ? ["-v"] : []), "."], {
      cwd: scratch,
      env,
      stdio: "inherit",
    });
    if (result.error?.code === "ENOENT") throw new Error("Install Go and put go on your PATH to run these checks.");
    if (result.error) throw result.error;
    return result.status ?? 1;
  } finally {
    await rm(scratch, { recursive: true, force: true });
  }
}

try {
  process.exitCode = await runVariant({ root, sourceFile: "solution.go", check });
} catch (error) {
  console.error(error.message);
  process.exitCode = 1;
}
