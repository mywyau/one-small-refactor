const { test } = require("node:test");
const { expect, chain, values } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect([6, 7, 3, 4, 5], values(solution.rotateRight(chain(3, 4, 5, 6, 7), 2)));
  expect([3, 1, 2], values(solution.rotateRight(chain(1, 2, 3), 4)));
  expect([9], values(solution.rotateRight(chain(9), 0)));
  expect([], values(solution.rotateRight(null, 13)));
});
