const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  const input1 = [2, 7, 2, 8, 0];
  const length1 = solution.removeElement(input1, 2);
  expect(3, length1);
  expect([0, 7, 8], input1.slice(0, length1).sort((left, right) => left - right));
  const input2 = [4, 4];
  const length2 = solution.removeElement(input2, 4);
  expect(0, length2);
  expect([], input2.slice(0, length2).sort((left, right) => left - right));
  const input3 = [];
  const length3 = solution.removeElement(input3, 1);
  expect(0, length3);
  expect([], input3.slice(0, length3).sort((left, right) => left - right));
  const input4 = [3];
  const length4 = solution.removeElement(input4, 9);
  expect(1, length4);
  expect([3], input4.slice(0, length4).sort((left, right) => left - right));
});
