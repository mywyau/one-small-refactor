const { test } = require("node:test");
const { expect, tree } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(6, solution.countNodes(tree(1, tree(2, tree(4), tree(5)), tree(3, tree(6), null))));
  expect(3, solution.countNodes(tree(1, tree(2), tree(3))));
  expect(2, solution.countNodes(tree(2, tree(1), null)));
  expect(0, solution.countNodes(null));
});
