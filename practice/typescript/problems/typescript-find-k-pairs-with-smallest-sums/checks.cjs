const { test } = require("node:test");
const { anyOrder } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  anyOrder([[1, 2], [1, 4], [5, 2]], solution.kSmallestPairs([1, 5, 9], [2, 4, 10], 3));
  anyOrder([[1, 0], [1, 0]], solution.kSmallestPairs([1, 1, 2], [0, 3], 2));
  anyOrder([[-2, -1], [-2, 3], [2, -1], [2, 3]], solution.kSmallestPairs([-2, 2], [-1, 3], 4));
});
