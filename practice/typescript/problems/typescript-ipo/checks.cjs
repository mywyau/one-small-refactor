const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(7, solution.findMaximizedCapital(2, 0, [2, 5, 8], [0, 1, 7]));
  expect(0, solution.findMaximizedCapital(3, 0, [3, 4], [1, 2]));
  expect(20, solution.findMaximizedCapital(2, 3, [8, 5, 9], [2, 3, 4]));
  expect(2, solution.findMaximizedCapital(1, 2, [0, 7], [0, 4]));
});
