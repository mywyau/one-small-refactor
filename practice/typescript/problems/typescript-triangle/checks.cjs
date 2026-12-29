const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(6, solution.minimumTotal([[3], [2, 6], [8, -1, 4], [7, 2, 5, 1]]));
  expect(-9, solution.minimumTotal([[-9]]));
  expect(-3, solution.minimumTotal([[0], [4, -3], [2, 0, 9]]));
});
