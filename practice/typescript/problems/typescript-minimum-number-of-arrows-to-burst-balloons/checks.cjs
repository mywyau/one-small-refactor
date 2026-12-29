const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(2, solution.findMinArrowShots([[1, 4], [4, 7], [8, 10]]));
  expect(2, solution.findMinArrowShots([[0, 9], [2, 3], [3, 4], [7, 8]]));
  expect(3, solution.findMinArrowShots([[1, 2], [3, 4], [5, 6]]));
  expect(0, solution.findMinArrowShots([]));
});
