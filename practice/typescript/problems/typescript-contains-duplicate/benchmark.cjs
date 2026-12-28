const { runBenchmark } = require("./benchmark-support.cjs");
const { Solution } = require("./solution.js");

function measure(size) {
  const nums = Array.from({ length: size }, (_, index) => index * 7919 % size);
  const solution = new Solution();
  const start = process.hrtime.bigint();
  const answer = solution.containsDuplicate(nums);
  const elapsed = process.hrtime.bigint() - start;
  if (answer !== false) throw new Error(`Incorrect result at input size ${size}`);
  return Number(elapsed) / 1_000_000;
}

runBenchmark(measure);
