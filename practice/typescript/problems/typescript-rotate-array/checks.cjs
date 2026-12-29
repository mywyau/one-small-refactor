const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  const input1 = [4, -1, 2, 7, 9];
  solution.rotate(input1, 2);
  expect([7, 9, 4, -1, 2], input1);
  const input2 = [8, 5, 1];
  solution.rotate(input2, 4);
  expect([1, 8, 5], input2);
  const input3 = [3, 9];
  solution.rotate(input3, 0);
  expect([3, 9], input3);
  const input4 = [];
  solution.rotate(input4, 8);
  expect([], input4);
});
