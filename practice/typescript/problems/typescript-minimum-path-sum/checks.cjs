const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(6, solution.minPathSum([[1, 8, 2], [2, 1, 9], [4, 1, 1]]));
  expect(9, solution.minPathSum([[2, 4, 3]]));
  expect(13, solution.minPathSum([[4], [2], [7]]));
  expect(0, solution.minPathSum([[0]]));
});
