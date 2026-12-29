const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(10, solution.maxSubarraySumCircular([5, -3, 5]));
  expect(-2, solution.maxSubarraySumCircular([-4, -2, -8]));
  expect(3, solution.maxSubarraySumCircular([1, -2, 3, -2]));
  expect(4, solution.maxSubarraySumCircular([4]));
});
