const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  const input1 = [[0, 1, 0], [0, 1, 0], [0, 1, 0]];
  solution.gameOfLife(input1);
  expect([[0, 0, 0], [1, 1, 1], [0, 0, 0]], input1);
  const input2 = [[1, 1], [1, 1]];
  solution.gameOfLife(input2);
  expect([[1, 1], [1, 1]], input2);
  const input3 = [[1]];
  solution.gameOfLife(input3);
  expect([[0]], input3);
  const input4 = [[1, 0], [1, 1]];
  solution.gameOfLife(input4);
  expect([[1, 1], [1, 1]], input4);
});
