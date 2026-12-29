const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(0, solution.trailingZeroes(0));
  expect(1, solution.trailingZeroes(8));
  expect(7, solution.trailingZeroes(30));
  expect(31, solution.trailingZeroes(125));
});
