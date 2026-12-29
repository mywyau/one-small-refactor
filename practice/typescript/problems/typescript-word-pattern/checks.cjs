const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(true, solution.wordPattern("abba", "red blue blue red"));
  expect(false, solution.wordPattern("abba", "red blue blue green"));
  expect(false, solution.wordPattern("aaaa", "red blue blue red"));
  expect(false, solution.wordPattern("ab", "red red"));
  expect(false, solution.wordPattern("ab", "red"));
});
