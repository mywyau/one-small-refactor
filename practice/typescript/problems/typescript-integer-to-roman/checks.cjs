const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect("LVIII", solution.intToRoman(58));
  expect("CMXLIV", solution.intToRoman(944));
  expect("MMMCMXCIX", solution.intToRoman(3999));
  expect("IV", solution.intToRoman(4));
});
