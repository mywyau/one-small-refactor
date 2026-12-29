const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(true, solution.isIsomorphic("paper", "title"));
  expect(false, solution.isIsomorphic("foo", "bar"));
  expect(false, solution.isIsomorphic("ab", "aa"));
  expect(false, solution.isIsomorphic("a", "ax"));
});
