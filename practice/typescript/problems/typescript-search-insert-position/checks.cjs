const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(2, solution.searchInsert([2, 4, 7, 9], 7));
  expect(2, solution.searchInsert([2, 4, 7, 9], 5));
  expect(0, solution.searchInsert([2, 4, 7, 9], 1));
  expect(4, solution.searchInsert([2, 4, 7, 9], 12));
});
