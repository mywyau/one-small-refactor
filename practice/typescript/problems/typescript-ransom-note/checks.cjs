const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(true, solution.canConstruct("aab", "baca"));
  expect(false, solution.canConstruct("aa", "bac"));
  expect(true, solution.canConstruct("abc", "cba"));
  expect(true, solution.canConstruct("", "word"));
});
