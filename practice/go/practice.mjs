import { spawnSync } from "node:child_process";
import { copyFile, mkdtemp, rm } from "node:fs/promises";
import os from "node:os";
import path from "node:path";
import { fileURLToPath } from "node:url";
import { runVariant } from "../support/variant-runner.mjs";

const root = fileURLToPath(new URL(".", import.meta.url));

async function check({ command, source, problem }) {
  const scratch = await mkdtemp(path.join(os.tmpdir(), "onesmallrefactor-go-"));
  try {
    const benchmarking = command === "benchmark";
    const support = ["go.mod", "models.go"];
    if (!benchmarking) {
      support.push("checks_test.go");
      if (process.env.OSR_CHECK_TIMING_FILE) support.push("timed_checks_test.go");
    }
    const checkFile = benchmarking ? "benchmark_test.go" : "solution_test.go";
    await Promise.all([
      copyFile(source, path.join(scratch, "solution.go")),
      copyFile(path.join(problem, checkFile), path.join(scratch, checkFile)),
      ...support.map((file) => copyFile(path.join(root, "support", file), path.join(scratch, file))),
    ]);

    const result = spawnSync("go", ["test", "-count=1", "-v", "."], {
      cwd: scratch,
      env: { ...process.env, GOWORK: "off", GOTOOLCHAIN: "local" },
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
