const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect("/var/run", solution.simplifyPath("/var//logs/../run/./"));
  expect("/", solution.simplifyPath("/../../"));
  expect("/a/.cache", solution.simplifyPath("/a/.../../.cache/"));
  expect("/a/b", solution.simplifyPath("/a//b"));
});
