const { test } = require("node:test");
const { expect, tree } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect([6, 5.5, 6], solution.averageOfLevels(tree(6, tree(2, tree(4), tree(8)), tree(9))));
  expect([-2, -2], solution.averageOfLevels(tree(-2, tree(-5), tree(1))));
  expect([8], solution.averageOfLevels(tree(8)));
  expect([], solution.averageOfLevels(null));
});
