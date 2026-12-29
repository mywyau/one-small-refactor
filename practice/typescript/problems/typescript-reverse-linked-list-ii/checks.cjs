const { test } = require("node:test");
const { expect, chain, values } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect([4, 2, 8, 6, 5], values(solution.reverseBetween(chain(4, 6, 8, 2, 5), 2, 4)));
  expect([3, 2, 1], values(solution.reverseBetween(chain(1, 2, 3), 1, 3)));
  expect([7], values(solution.reverseBetween(chain(7), 1, 1)));
  expect([3, 4, 5], values(solution.reverseBetween(chain(3, 4, 5), 2, 2)));
});
