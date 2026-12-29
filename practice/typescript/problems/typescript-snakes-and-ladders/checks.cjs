const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(1, solution.snakesAndLadders([[-1, -1, -1], [-1, -1, -1], [-1, 9, -1]]));
  expect(2, solution.snakesAndLadders([[-1, -1, -1], [-1, -1, -1], [-1, -1, -1]]));
  expect(1, solution.snakesAndLadders([[-1, 1], [1, -1]]));
  expect(-1, solution.snakesAndLadders([[1, 1, -1], [1, 1, 1], [-1, 1, 1]]));
});
