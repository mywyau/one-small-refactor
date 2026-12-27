const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");

test("examples and edge cases", () => {
  const solution = new Solution();
  const first = [1, 3, 7, 9];
  const second = [2, 3, 9, 10];
  expect(2, solution.countSharedReadings(first, second));
  expect([1, 3, 7, 9], first);
  expect([2, 3, 9, 10], second);
  expect(0, solution.countSharedReadings([], [1, 2]));
  expect(0, solution.countSharedReadings([1, 2], []));
  expect(0, solution.countSharedReadings([1, 2], [3, 4]));
  expect(3, solution.countSharedReadings([-5, -2, 0, 4], [-5, -3, 0, 3, 4]));
  expect(1, solution.countSharedReadings([7], [7]));
  expect(1, solution.countSharedReadings([1, 2, 3], [3]));
});
