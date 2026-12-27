const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");

test("examples and edge cases", () => {
  const solution = new Solution();
  expect([8, 5, 2], solution.countdown(8, 3));
  expect([6, 3, 0], solution.countdown(6, 3));
  expect([0], solution.countdown(0, 4));
  expect([4], solution.countdown(4, 9));
  expect([3, 2, 1, 0], solution.countdown(3, 1));
});
