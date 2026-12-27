const { writeFileSync } = require("node:fs");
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

for (let warmup = 0; warmup < 5; warmup += 1) measure(1024);
const samples = [1024, 2048, 4096].map((size) => {
  const times = Array.from({ length: 5 }, () => measure(size)).sort((a, b) => a - b);
  return { size, medianMs: times[2] };
});

const file = process.env.OSR_BENCHMARK_FILE;
if (file) writeFileSync(file, JSON.stringify(samples));
else console.log(JSON.stringify(samples));
