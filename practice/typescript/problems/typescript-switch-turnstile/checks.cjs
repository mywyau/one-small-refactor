const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");

test("examples and edge cases", () => {
  const solution = new Solution();
  expect(0, solution.countEntries([]));
  expect(0, solution.countEntries(["push", "push"]));
  expect(1, solution.countEntries(["coin", "coin", "push", "push"]));
  expect(2, solution.countEntries(["coin", "push", "coin", "push"]));
  expect(1, solution.countEntries(["coin", "push", "push", "coin", "reset", "push"]));
  expect(1, solution.countEntries(["coin", "noise", "push"]));
});
