import { spawnSync } from "node:child_process";
import { createRequire } from "node:module";
import { copyFile, mkdtemp, readFile, rm, stat, writeFile } from "node:fs/promises";
import os from "node:os";
import path from "node:path";
import { fileURLToPath } from "node:url";
import { runVariant } from "../support/variant-runner.mjs";

const root = fileURLToPath(new URL(".", import.meta.url));
const require = createRequire(import.meta.url);

function runNode(args, cwd, env = process.env) {
  const result = spawnSync(process.execPath, args, { cwd, env, stdio: "inherit" });
  if (result.error) throw result.error;
  return result.status ?? 1;
}

async function check({ command, source, problem }) {
  const example = command === "example";
  const scratch = await mkdtemp(path.join(example ? path.dirname(source) : os.tmpdir(), "onesmallrefactor-typescript-"));
  try {
    const benchmarking = command === "benchmark";
    const fixture = path.join(problem, "benchmark.cjs");
    const dedicated = benchmarking && await stat(fixture).then((file) => file.isFile(), (error) => {
      if (error.code === "ENOENT") return false;
      throw error;
    });
    await Promise.all([
      copyFile(source, path.join(scratch, "solution.ts")),
      copyFile(path.join(root, "support", "models.ts"), path.join(scratch, "models.ts")),
      dedicated ? copyFile(fixture, path.join(scratch, "benchmark.cjs"))
        : copyFile(path.join(problem, "checks.cjs"), path.join(scratch, "checks.cjs")),
      benchmarking || example ? copyFile(path.join(root, "support", "benchmark-support.cjs"), path.join(scratch, "benchmark-support.cjs"))
        : copyFile(path.join(root, "support", "check-helpers.cjs"), path.join(scratch, "check-helpers.cjs")),
    ]);
    if (example || (benchmarking && !dedicated)) {
      const checkFile = path.join(scratch, "checks.cjs");
      const checks = await readFile(checkFile, "utf8");
      const linked = checks.replace('require("node:test")', 'require("./benchmark-checks.cjs")');
      if (linked === checks) throw new Error("Could not load the exercise checks for benchmarking.");
      await Promise.all([
        writeFile(checkFile, linked),
        copyFile(path.join(root, "support", "benchmark-checks.cjs"), path.join(scratch, "benchmark-checks.cjs")),
        copyFile(path.join(root, "support", "check-helpers.cjs"), path.join(scratch, "check-helpers.cjs")),
      ]);
    }

    const sources = ["solution.ts", "models.ts"];
    if (command === "check") {
      const typeChecks = "type-checks.ts";
      try {
        await copyFile(path.join(problem, typeChecks), path.join(scratch, typeChecks));
        sources.push(typeChecks);
      } catch (error) {
        if (error.code !== "ENOENT") throw error;
      }
    }

    const compiled = runNode([require.resolve("typescript/lib/tsc.js"), "--target", "es2022", "--module", "commonjs", "--strict", "--noEmitOnError", "--pretty", "false", ...sources], scratch);
    if (compiled !== 0) return compiled;
    if (example) return runNode(["benchmark-checks.cjs"], scratch, { ...process.env, OSR_DEBUG_EXAMPLE: "1" });
    if (benchmarking) return runNode([dedicated ? "benchmark.cjs" : "benchmark-checks.cjs"], scratch);
    const checks = process.env.OSR_CHECK_TIMING_FILE ? "timed-checks.cjs" : "checks.cjs";
    if (checks === "timed-checks.cjs") {
      await copyFile(path.join(root, "support", checks), path.join(scratch, checks));
    }
    return runNode(["--test", checks], scratch);
  } finally {
    await rm(scratch, { recursive: true, force: true });
  }
}

try {
  process.exitCode = await runVariant({ root, sourceFile: "solution.ts", check });
} catch (error) {
  console.error(error.message);
  process.exitCode = 1;
}
