import { Sandbox } from "@vercel/sandbox";

const sandboxDirectory = "/vercel/sandbox";
const outputLimit = 32_000;
const timeoutMs = 20_000;

export async function runHostedPython(id, files, requestSignal) {
  const deadline = AbortSignal.timeout(timeoutMs);
  const signal = AbortSignal.any([deadline, requestSignal]);
  let sandbox;
  let output = "";

  try {
    signal.throwIfAborted();
    sandbox = await Sandbox.create({
      image: "vercel/sandbox/python:3.14",
      networkPolicy: "deny-all",
      persistent: false,
      resources: { vcpus: 1 },
      timeout: 25_000,
      signal: deadline,
    });
    signal.throwIfAborted();
    await sandbox.writeFiles(files, { signal });
    const command = await sandbox.runCommand({
      cmd: "python3",
      args: ["practice", "check", id, "1"],
      cwd: sandboxDirectory,
      detached: true,
      signal,
    });

    for await (const { data } of command.logs({ signal })) {
      const remaining = outputLimit - output.length;
      output += data.slice(0, remaining);
      if (data.length > remaining) {
        return { passed: false, output: output.trimEnd() + "\n\nThe checks exceeded the output limit." };
      }
    }

    const { exitCode, durationMs } = await command.wait({ signal });
    const passed = exitCode === 0;
    return { passed, output: output.trimEnd(), durationMs: passed ? durationMs : undefined };
  } catch (error) {
    if (deadline.aborted && !requestSignal.aborted) {
      return {
        passed: false,
        status: "timed-out",
        output: [output.trimEnd(), `The check run timed out after ${timeoutMs / 1000} seconds. Check your solution for an infinite loop.`].filter(Boolean).join("\n"),
      };
    }
    throw error;
  } finally {
    if (sandbox) {
      await sandbox.stop({ signal: AbortSignal.timeout(3_000) }).catch((error) => {
        console.error("Could not stop the Python sandbox immediately", error.name);
      });
    }
  }
}
