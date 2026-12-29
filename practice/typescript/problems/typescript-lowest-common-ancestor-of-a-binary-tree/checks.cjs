const { test } = require("node:test");
const { expect, tree } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


function find(root, value) {
  if (root === null || root.val === value) return root;
  return find(root.left, value) ?? find(root.right, value);
}

test("examples and edge cases", () => {
  const solution = new Solution();
  const input1 = tree(9, tree(3, tree(1), tree(5)), tree(12, tree(10), tree(15)));
  expect(true, find(input1, 9) === solution.lowestCommonAncestor(input1, find(input1, 1), find(input1, 15)));
  const input2 = tree(9, tree(3, tree(1), tree(5)), tree(12, tree(10), tree(15)));
  expect(true, find(input2, 3) === solution.lowestCommonAncestor(input2, find(input2, 3), find(input2, 5)));
  const input3 = tree(1, null, tree(2, null, tree(3)));
  expect(true, find(input3, 2) === solution.lowestCommonAncestor(input3, find(input3, 2), find(input3, 3)));
});
