const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(8, solution.lengthOfLastWord("   one  small refactor  "));
  expect(5, solution.lengthOfLastWord("swift"));
  expect(1, solution.lengthOfLastWord("a b"));
  expect(4, solution.lengthOfLastWord("word   "));
});
