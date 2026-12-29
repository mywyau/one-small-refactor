const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(4, solution.maximalSquare([["1", "1", "0"], ["1", "1", "1"], ["0", "1", "1"]]));
  expect(0, solution.maximalSquare([["0", "0"]]));
  expect(9, solution.maximalSquare([["1", "1", "1"], ["1", "1", "1"], ["1", "1", "1"]]));
  expect(1, solution.maximalSquare([["1"]]));
});
