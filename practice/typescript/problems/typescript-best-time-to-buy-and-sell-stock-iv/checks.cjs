const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(11, solution.maxProfit(2, [2, 7, 3, 9, 4]));
  expect(7, solution.maxProfit(1, [2, 7, 3, 9, 4]));
  expect(10, solution.maxProfit(9, [4, 2, 6, 1, 7]));
  expect(0, solution.maxProfit(0, [2, 8]));
  expect(0, solution.maxProfit(2, [6]));
});
