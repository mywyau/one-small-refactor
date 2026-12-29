const { test } = require("node:test");
const { anyOrder } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  anyOrder([[1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]], solution.combine(4, 2));
  anyOrder([[1, 2, 3]], solution.combine(3, 3));
  anyOrder([[1], [2], [3]], solution.combine(3, 1));
});
