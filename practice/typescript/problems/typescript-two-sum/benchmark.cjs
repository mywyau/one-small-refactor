const { runBenchmark } = require("./benchmark-support.cjs");
const { Solution } = require("./solution.js");

function measure(size) {
  const first = size - 2;
  const second = size - 1;
  const nums = Array.from({ length: size }, (_, index) => index < first ? first - 1 - index : index);
  const target = nums[first] + nums[second];
  const solution = new Solution();

  const start = process.hrtime.bigint();
  const answer = solution.twoSum(nums, target);
  const elapsed = process.hrtime.bigint() - start;

  if (!Array.isArray(answer) || answer.length !== 2
    || !((answer[0] === first && answer[1] === second) || (answer[0] === second && answer[1] === first))) {
    throw new Error(`Incorrect result at input size ${size}`);
  }
  return Number(elapsed) / 1_000_000;
}

runBenchmark(measure);
