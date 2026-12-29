const { test } = require("node:test");
const { expect, tree } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(455, solution.sumNumbers(tree(2, tree(1, tree(7), tree(5)), tree(3))));
  expect(3, solution.sumNumbers(tree(0, tree(1), tree(2))));
  expect(7, solution.sumNumbers(tree(7)));
  expect(0, solution.sumNumbers(null));
});
