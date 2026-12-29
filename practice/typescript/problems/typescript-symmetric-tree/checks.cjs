const { test } = require("node:test");
const { expect, tree } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(true, solution.isSymmetric(null));
  expect(true, solution.isSymmetric(tree(1, tree(3, tree(7), tree(8)), tree(3, tree(8), tree(7)))));
  expect(false, solution.isSymmetric(tree(1, tree(2, null, tree(3)), tree(2, null, tree(3)))));
  expect(false, solution.isSymmetric(tree(4, tree(2), tree(1))));
});
