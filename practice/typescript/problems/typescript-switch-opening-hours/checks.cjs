const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");

test("examples and edge cases", () => {
  const solution = new Solution();
  expect(9, solution.openingHour("mon"));
  expect(9, solution.openingHour("tue"));
  expect(9, solution.openingHour("wed"));
  expect(9, solution.openingHour("thu"));
  expect(9, solution.openingHour("fri"));
  expect(10, solution.openingHour("sat"));
  expect(10, solution.openingHour("sun"));
  expect(-1, solution.openingHour("Monday"));
  expect(-1, solution.openingHour(""));
});
