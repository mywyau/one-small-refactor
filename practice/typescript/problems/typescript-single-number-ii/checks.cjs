const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(-5, solution.singleNumber([2, 7, 7, 2, 2, 7, -5]));
  expect(6, solution.singleNumber([4, 4, 4, 6]));
  expect(0, solution.singleNumber([-1, -1, -1, 0]));
  expect(9, solution.singleNumber([9]));
});
