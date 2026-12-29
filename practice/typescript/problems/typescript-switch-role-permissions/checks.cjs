const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");

test("examples and edge cases", () => {
  const solution = new Solution();
  expect("read", solution.rolePermissions("viewer"));
  expect("write,read", solution.rolePermissions("editor"));
  expect("admin,write,read", solution.rolePermissions("admin"));
  expect("", solution.rolePermissions("guest"));
  expect("", solution.rolePermissions(""));
});
