const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(13, solution.maxProfit([2, 7, 3, 6, 4, 9]));
  expect(4, solution.maxProfit([1, 2, 5]));
  expect(0, solution.maxProfit([7, 5, 3]));
  expect(0, solution.maxProfit([6]));
});
