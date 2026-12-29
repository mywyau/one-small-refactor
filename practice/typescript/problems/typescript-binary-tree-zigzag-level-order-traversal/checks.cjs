const { test } = require("node:test");
const { expect, tree } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect([[4], [7, 2], [1, 3, 5, 9]], solution.zigzagLevelOrder(tree(4, tree(2, tree(1), tree(3)), tree(7, tree(5), tree(9)))));
  expect([[1], [2], [3, 4]], solution.zigzagLevelOrder(tree(1, null, tree(2, tree(3), tree(4)))));
  expect([], solution.zigzagLevelOrder(null));
  expect([[8]], solution.zigzagLevelOrder(tree(8)));
});
