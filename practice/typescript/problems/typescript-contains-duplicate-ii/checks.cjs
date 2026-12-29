const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(true, solution.containsNearbyDuplicate([2, 9, 2, 3], 2));
  expect(false, solution.containsNearbyDuplicate([1, 2, 3, 1], 2));
  expect(true, solution.containsNearbyDuplicate([1, 0, 1, 1], 1));
  expect(false, solution.containsNearbyDuplicate([6, 6], 0));
});
