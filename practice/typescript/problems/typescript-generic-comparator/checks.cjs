const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");

test("uses the supplied comparison and returns the first value on ties", () => {
  const solution = new Solution();
  const byLength = (a, b) => a.length - b.length;
  expect("lemur", solution.higher("owl", "lemur", byLength));
  expect("dog", solution.higher("dog", "cat", byLength));
  expect("elephant", solution.higher("elephant", "fox", byLength));
  expect(8, solution.higher(8, 3, (a, b) => a - b));
  expect(3, solution.higher(8, 3, (a, b) => b - a));
});
