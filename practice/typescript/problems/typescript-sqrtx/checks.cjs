const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(0, solution.mySqrt(0));
  expect(3, solution.mySqrt(15));
  expect(4, solution.mySqrt(16));
  expect(46340, solution.mySqrt(2147483647));
  expect(1, solution.mySqrt(1));
});
