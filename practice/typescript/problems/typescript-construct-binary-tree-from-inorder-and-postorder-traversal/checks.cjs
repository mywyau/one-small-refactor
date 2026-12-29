const { test } = require("node:test");
const { treeEq, tree } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  treeEq(tree(5, tree(2, tree(-1), tree(3)), tree(8)), solution.buildTree([-1, 2, 3, 5, 8], [-1, 3, 2, 8, 5]));
  treeEq(tree(3, tree(2, tree(1), null), null), solution.buildTree([1, 2, 3], [1, 2, 3]));
  treeEq(tree(9), solution.buildTree([9], [9]));
  treeEq(null, solution.buildTree([], []));
});
