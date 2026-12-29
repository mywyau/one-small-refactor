const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(3, solution.calculate("7 - (2 + (3 - 1))"));
  expect(15, solution.calculate("-(2-5)+12"));
  expect(0, solution.calculate("1-(-2+3)"));
  expect(123, solution.calculate(" 123 "));
  expect(-4, solution.calculate("0-12+8"));
});
