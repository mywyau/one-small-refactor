const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect("10001", solution.addBinary("1011", "110"));
  expect("0", solution.addBinary("0", "0"));
  expect("1000", solution.addBinary("111", "1"));
  expect("111", solution.addBinary("101", "10"));
});
