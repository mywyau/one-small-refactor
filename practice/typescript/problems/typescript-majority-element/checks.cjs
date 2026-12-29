const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(5, solution.majorityElement([5, 8, 5, 6, 5, 5, 9]));
  expect(-3, solution.majorityElement([-3]));
  expect(2, solution.majorityElement([1, 2, 2]));
  expect(4, solution.majorityElement([4, 4, 1, 1, 4]));
});
