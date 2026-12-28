const { writeFileSync } = require("node:fs");

function runBenchmark(measure, sizes = [1024, 2048, 4096]) {
  for (let warmup = 0; warmup < 5; warmup += 1) measure(sizes[0]);
  const samples = sizes.map((size) => {
    const times = Array.from({ length: 5 }, () => measure(size)).sort((a, b) => a - b);
    return { size, medianMs: times[2] };
  });

  const file = process.env.OSR_BENCHMARK_FILE;
  if (file) writeFileSync(file, JSON.stringify(samples));
  else console.log(JSON.stringify(samples));
}

module.exports = { runBenchmark };
