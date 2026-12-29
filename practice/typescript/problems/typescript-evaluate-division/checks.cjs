const { test } = require("node:test");
const { expect, near } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


function nearArray(expected, actual) {
  expect(expected.length, actual.length);
  expected.forEach((value, index) => near(value, actual[index]));
}

test("examples and edge cases", () => {
  const solution = new Solution();
  nearArray([8, 0.125, 1, -1], solution.calcEquation([["a", "b"], ["b", "c"]], [2, 4], [["a", "c"], ["c", "a"], ["c", "c"], ["a", "missing"]]));
  nearArray([-1, 0.2], solution.calcEquation([["p", "q"], ["x", "y"]], [3, 5], [["p", "y"], ["y", "x"]]));
});
