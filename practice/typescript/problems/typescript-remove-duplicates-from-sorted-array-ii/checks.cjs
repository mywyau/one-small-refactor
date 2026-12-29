const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  const input1 = [-1, -1, -1, 0, 2, 2, 2, 7];
  const length1 = solution.removeDuplicates(input1);
  expect(6, length1);
  expect([-1, -1, 0, 2, 2, 7], input1.slice(0, length1));
  const input2 = [6, 6];
  const length2 = solution.removeDuplicates(input2);
  expect(2, length2);
  expect([6, 6], input2.slice(0, length2));
  const input3 = [];
  const length3 = solution.removeDuplicates(input3);
  expect(0, length3);
  expect([], input3.slice(0, length3));
  const input4 = [1, 2, 3];
  const length4 = solution.removeDuplicates(input4);
  expect(3, length4);
  expect([1, 2, 3], input4.slice(0, length4));
});
