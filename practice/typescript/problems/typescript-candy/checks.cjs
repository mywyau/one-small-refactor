const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(7, solution.candy([1, 4, 3, 2]));
  expect(3, solution.candy([3, 3, 3]));
  expect(9, solution.candy([5, 2, 1, 4, 3]));
  expect(1, solution.candy([7]));
});
