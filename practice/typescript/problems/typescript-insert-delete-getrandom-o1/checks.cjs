const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { RandomizedSet } = require("./solution.js");

test("set operations", () => {
  const values = new RandomizedSet();
  expect(false, values.remove(7));
  expect(true, values.insert(7));
  expect(false, values.insert(7));
  expect(7, values.getRandom());
  expect(true, values.insert(-4));
  expect(true, values.insert(9));
  expect(true, [7, -4, 9].includes(values.getRandom()));
  expect(true, values.remove(7));
  expect(true, values.remove(9));
  expect(false, values.remove(9));
  expect(-4, values.getRandom());
  expect(true, values.remove(-4));
  expect(true, values.insert(9));
  expect(9, values.getRandom());
});
