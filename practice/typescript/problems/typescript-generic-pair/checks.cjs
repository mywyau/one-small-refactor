const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Pair } = require("./solution.js");

test("swapping returns a reversed pair and keeps the original values", () => {
  const platform = new Pair("platform", 7);
  const reversed = platform.swap();
  expect("platform", platform.left());
  expect(7, platform.right());
  expect(7, reversed.left());
  expect("platform", reversed.right());

  const message = new Pair(false, "");
  const swapped = message.swap();
  expect("", swapped.left());
  expect(false, swapped.right());
  expect(false, swapped.swap().left());
  expect("", swapped.swap().right());
});
