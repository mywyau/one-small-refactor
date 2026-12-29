const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


test("examples and edge cases", () => {
  const solution = new Solution();
  expect(true, solution.isPalindrome(1221));
  expect(true, solution.isPalindrome(12321));
  expect(false, solution.isPalindrome(-121));
  expect(false, solution.isPalindrome(120));
  expect(true, solution.isPalindrome(0));
  expect(false, solution.isPalindrome(2147483647));
});
