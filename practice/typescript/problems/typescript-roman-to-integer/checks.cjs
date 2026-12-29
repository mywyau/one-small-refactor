const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(42, solution.romanToInt("XLII"));
  expect(444, solution.romanToInt("CDXLIV"));
  expect(2026, solution.romanToInt("MMXXVI"));
  expect(9, solution.romanToInt("IX"));
  expect(3, solution.romanToInt("III"));
});
