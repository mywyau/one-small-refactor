const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(true, solution.isSubsequence("acd", "abcde"));
  expect(false, solution.isSubsequence("aec", "abcde"));
  expect(true, solution.isSubsequence("", "sample"));
  expect(false, solution.isSubsequence("aaa", "aa"));
});
