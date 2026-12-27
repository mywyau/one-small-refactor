const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");

test("examples and edge cases", () => {
  const solution = new Solution();
  expect(3, solution.completeRows(8));
  expect(0, solution.completeRows(0));
  expect(1, solution.completeRows(1));
  expect(1, solution.completeRows(2));
  expect(2, solution.completeRows(3));
  expect(3, solution.completeRows(6));
  expect(140, solution.completeRows(9999));
});
