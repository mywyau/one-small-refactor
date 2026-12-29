const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(2, solution.minMutation("AACCGGTT", "AAACGGTA", ["AACCGGTA", "AAACGGTA"]));
  expect(-1, solution.minMutation("AAAAAAAA", "CCCCCCCC", ["CAAAAAAA", "CCAAAAAA"]));
  expect(1, solution.minMutation("AACCGGTT", "AACCGGTA", ["AACCGGTA"]));
  expect(-1, solution.minMutation("AAAACCCC", "CCCCCCCC", ["AAAACCCA"]));
});
