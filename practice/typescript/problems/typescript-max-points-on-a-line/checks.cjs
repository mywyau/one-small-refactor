const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(4, solution.maxPoints([[0, 0], [2, 2], [-2, -2], [4, 4], [1, 3]]));
  expect(3, solution.maxPoints([[3, 0], [3, 5], [3, -6], [4, 2]]));
  expect(3, solution.maxPoints([[1, 4], [5, 4], [9, 4], [3, 9]]));
  expect(1, solution.maxPoints([[1, 1]]));
});
