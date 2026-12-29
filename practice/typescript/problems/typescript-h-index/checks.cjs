const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(3, solution.hIndex([7, 1, 4, 0, 4]));
  expect(1, solution.hIndex([1, 1, 3]));
  expect(0, solution.hIndex([0, 0]));
  expect(2, solution.hIndex([50, 60]));
});
