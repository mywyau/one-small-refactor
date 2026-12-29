const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(2, solution.findPeakElement([1, 4, 8, 6, 3]));
  expect(0, solution.findPeakElement([9, 5, 1]));
  expect(2, solution.findPeakElement([2, 5, 10]));
  expect(0, solution.findPeakElement([7]));
});
