const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(11, solution.maxProfit([2, 7, 3, 9, 4]));
  expect(0, solution.maxProfit([9, 8, 5, 1]));
  expect(4, solution.maxProfit([1, 2, 3, 5]));
  expect(10, solution.maxProfit([4, 2, 6, 1, 7]));
});
