const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(3, solution.strStr("cababc", "abc"));
  expect(4, solution.strStr("mississippi", "issip"));
  expect(-1, solution.strStr("aaaaa", "b"));
  expect(0, solution.strStr("test", ""));
  expect(2, solution.strStr("ababababca", "abababca"));
});
