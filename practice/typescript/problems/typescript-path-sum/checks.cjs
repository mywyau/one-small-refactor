const { test } = require("node:test");
const { expect, tree } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(true, solution.hasPathSum(tree(4, tree(2, tree(1), null), tree(7, tree(-3), null)), 7));
  expect(false, solution.hasPathSum(tree(4, tree(2, tree(1), null), tree(7, tree(-3), null)), 6));
  expect(false, solution.hasPathSum(null, 0));
  expect(true, solution.hasPathSum(tree(-2, null, tree(-3)), -5));
});
