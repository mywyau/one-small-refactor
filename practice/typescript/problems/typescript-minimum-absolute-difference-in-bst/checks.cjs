const { test } = require("node:test");
const { expect, tree } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(1, solution.getMinimumDifference(tree(7, tree(3, tree(1), tree(6)), tree(11))));
  expect(3, solution.getMinimumDifference(tree(4, tree(1), tree(10))));
  expect(5, solution.getMinimumDifference(tree(8, null, tree(13))));
  expect(1, solution.getMinimumDifference(tree(2, tree(1), null)));
});
