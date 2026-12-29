const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(["-3->-2", "0->1", "5"], solution.summaryRanges([-3, -2, 0, 1, 5]));
  expect(["7"], solution.summaryRanges([7]));
  expect([], solution.summaryRanges([]));
  expect(["-2147483648", "2147483647"], solution.summaryRanges([-2147483648, 2147483647]));
});
