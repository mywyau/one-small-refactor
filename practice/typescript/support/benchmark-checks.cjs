const { runBenchmark } = require("./benchmark-support.cjs");

const checks = [];
let clock;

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
      return measureCall(() => Reflect.apply(target, receiver, args));
    },
    construct(target, args, constructor) {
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

  runBenchmark((repetitions) => {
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
