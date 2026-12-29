const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect("AEIBDFHJCG", solution.convert("ABCDEFGHIJ", 3));
  expect("AGBFCED", solution.convert("ABCDEFG", 4));
  expect("solo", solution.convert("solo", 1));
  expect("tiny", solution.convert("tiny", 9));
});
