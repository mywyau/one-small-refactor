const { test } = require("node:test");
const { anyOrder } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  anyOrder([0, 9], solution.findSubstring("barfoofoofoobar", ["foo", "bar"]));
  anyOrder([0, 1, 2], solution.findSubstring("aaaaaa", ["aa", "aa"]));
  anyOrder([], solution.findSubstring("bluegreenred", ["blue", "blue"]));
  anyOrder([0, 3], solution.findSubstring("catdogcat", ["cat", "dog"]));
});
