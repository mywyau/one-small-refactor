const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(3, solution.minSubArrayLen(11, [1, 2, 3, 4, 5]));
  expect(1, solution.minSubArrayLen(5, [5, 1]));
  expect(0, solution.minSubArrayLen(9, [1, 1, 1]));
  expect(2, solution.minSubArrayLen(8, [4, 4, 3]));
});
