const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect([1, 3], solution.searchRange([2, 4, 4, 4, 7], 4));
  expect([-1, -1], solution.searchRange([2, 4, 7], 6));
  expect([-1, -1], solution.searchRange([], 5));
  expect([1, 2], solution.searchRange([0, 2147483647, 2147483647], 2147483647));
});
