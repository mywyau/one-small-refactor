const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(2, solution.uniquePathsWithObstacles([[0, 0, 0], [0, 1, 0], [0, 0, 0]]));
  expect(0, solution.uniquePathsWithObstacles([[1, 0], [0, 0]]));
  expect(0, solution.uniquePathsWithObstacles([[0, 0], [0, 1]]));
  expect(3, solution.uniquePathsWithObstacles([[0, 0, 0], [0, 0, 0]]));
});
