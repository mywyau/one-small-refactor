const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(["go    slow", "and steady"], solution.fullJustify(["go", "slow", "and", "steady"], 10));
  expect(["a  b c", "long  "], solution.fullJustify(["a", "b", "c", "long"], 6));
  expect(["alone", "a    "], solution.fullJustify(["alone", "a"], 5));
  expect(["one two   "], solution.fullJustify(["one", "two"], 10));
});
