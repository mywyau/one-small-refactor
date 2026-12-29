const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect("inter", solution.longestCommonPrefix(["interview", "internet", "internal"]));
  expect("", solution.longestCommonPrefix(["abc", "xyz"]));
  expect("same", solution.longestCommonPrefix(["same", "same"]));
  expect("", solution.longestCommonPrefix(["", "empty"]));
});
