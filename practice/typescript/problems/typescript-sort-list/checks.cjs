const { test } = require("node:test");
const { expect, chain, values } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect([-3, -3, 0, 4, 6], values(solution.sortList(chain(6, -3, 4, 0, -3))));
  expect([1, 2], values(solution.sortList(chain(2, 1))));
  expect([4], values(solution.sortList(chain(4))));
  expect([], values(solution.sortList(null)));
});
