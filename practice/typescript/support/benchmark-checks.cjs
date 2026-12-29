const { runBenchmark } = require("./benchmark-support.cjs");

const checks = [];
const example = process.env.OSR_DEBUG_EXAMPLE === "1";
const exampleFinished = Symbol("exercise example finished");
let clock;
let exampleDepth = 0;

function tryExampleCall(call) {
  exampleDepth++;
  try {
    return call();
  } finally {
    exampleDepth--;
  }
}

function test(name, run) {
  if (typeof run !== "function") throw new Error(`Unsupported benchmark check: ${name}`);
  checks.push(run);
}

module.exports = { test };

function measureCall(call) {
  if (!clock) return call();
  const outer = clock.depth++ === 0;
  const start = outer ? process.hrtime.bigint() : 0n;
  try {
    return call();
  } finally {
    clock.depth--;
    if (outer) {
      clock.elapsed += process.hrtime.bigint() - start;
      clock.calls++;
    }
  }
}

function wrapped(fn) {
  return new Proxy(fn, {
    apply(target, receiver, args) {
      if (example && exampleDepth === 0) {
        const result = tryExampleCall(() => Reflect.apply(target, receiver, args));
        const finish = (value) => {
          console.log(value === undefined ? args.find(Array.isArray) : value);
          throw exampleFinished;
        };
        return result?.then ? result.then(finish) : finish(result);
      }
      return measureCall(() => Reflect.apply(target, receiver, args));
    },
    construct(target, args, constructor) {
      if (example) return tryExampleCall(() => Reflect.construct(target, args, constructor));
      return measureCall(() => Reflect.construct(target, args, constructor));
    },
  });
}

function wrapMethods(object) {
  if (!object) return;
  for (const key of Reflect.ownKeys(object)) {
    if (key === "constructor") continue;
    const descriptor = Object.getOwnPropertyDescriptor(object, key);
    for (const member of ["value", "get", "set"]) {
      if (typeof descriptor[member] === "function" && descriptor.configurable) {
        descriptor[member] = wrapped(descriptor[member]);
        Object.defineProperty(object, key, descriptor);
      }
    }
  }
}

async function runExample() {
  try {
    for (const check of checks) await check();
    throw new Error("The exercise example did not call a solution function. Try a custom call in Debug inputs.");
  } catch (error) {
    if (error !== exampleFinished) throw error;
  }
}

if (require.main === module) {
  const solution = require("./solution.js");
  for (const [name, value] of Object.entries(solution)) {
    if (typeof value === "function") {
      wrapMethods(value.prototype);
      wrapMethods(value);
      solution[name] = wrapped(value);
    }
  }
  require("./checks.cjs");
  if (!checks.length) throw new Error("The exercise did not register any checks.");

  if (example) {
    runExample().catch((error) => {
      console.error(error);
      process.exitCode = 1;
    });
  } else runBenchmark((repetitions) => {
    clock = { depth: 0, calls: 0, elapsed: 0n };
    try {
      for (let i = 0; i < repetitions; i++) {
        for (const check of checks) {
          if (check()?.then) throw new Error("Asynchronous checks require a dedicated benchmark.");
        }
      }
      if (!clock.calls) throw new Error("The checks did not call a measurable solution method.");
      return Number(clock.elapsed) / 1_000_000;
    } finally {
      clock = null;
    }
  }, [1, 2, 4]);
}
