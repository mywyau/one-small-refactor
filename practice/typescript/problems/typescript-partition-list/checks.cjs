const { test } = require("node:test");
const { expect, chain, values } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect([1, 2, 3, 5, 4, 3], values(solution.partition(chain(3, 5, 1, 4, 2, 3), 3)));
  expect([2, 4], values(solution.partition(chain(4, 2), 3)));
  expect([0], values(solution.partition(chain(0), 0)));
  expect([], values(solution.partition(null, 3)));
});
