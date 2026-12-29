const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect("speak then listen", solution.reverseWords("  listen   then speak "));
  expect("word", solution.reverseWords("word"));
  expect("second first", solution.reverseWords("first   second"));
  expect("c b a", solution.reverseWords(" a b c "));
});
