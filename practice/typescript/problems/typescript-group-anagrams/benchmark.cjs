const { runBenchmark } = require("./benchmark-support.cjs");
const { Solution } = require("./solution.js");

function measure(size) {
  const words = new Array(size);
  const partners = new Map();
  for (let group = 0; group < size / 2; group++) {
    const letters = [];
    let code = group;
    // Each place uses a disjoint alphabet so two groups cannot be anagrams.
    for (let place = 0; place < 5; place++) {
      letters.push(String.fromCharCode("a".charCodeAt(0) + 5 * place + code % 5));
      code = Math.floor(code / 5);
    }
    const first = letters.join("");
    const second = letters.reverse().join("");
    words[group] = first;
    words[size - 1 - group] = second;
    partners.set(first, second);
    partners.set(second, first);
  }
  const solution = new Solution();

  const start = process.hrtime.bigint();
  const answer = solution.groupAnagrams(words);
  const elapsed = process.hrtime.bigint() - start;

  if (!Array.isArray(answer) || answer.length !== size / 2) {
    throw new Error(`Incorrect result at input size ${size}`);
  }
  for (const group of answer) {
    if (!Array.isArray(group) || group.length !== 2 || !partners.has(group[0]) || partners.get(group[0]) !== group[1]) {
      throw new Error(`Incorrect group at input size ${size}`);
    }
    partners.delete(group[0]);
    partners.delete(group[1]);
  }
  return Number(elapsed) / 1_000_000;
}

runBenchmark(measure);
