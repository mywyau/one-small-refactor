const { test } = require("node:test");
const { expect, chain, values } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect([2, 4], values(solution.deleteDuplicates(chain(1, 1, 2, 3, 3, 4))));
  expect([], values(solution.deleteDuplicates(chain(2, 2, 2))));
  expect([1, 2, 3], values(solution.deleteDuplicates(chain(1, 2, 3))));
  expect([1, 3], values(solution.deleteDuplicates(chain(1, 2, 2, 3, 4, 4))));
});
