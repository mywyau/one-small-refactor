const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");

test("examples and edge cases", () => {
  const solution = new Solution();
  expect("stop", solution.trafficAction("red"));
  expect("wait", solution.trafficAction("yellow"));
  expect("go", solution.trafficAction("green"));
  expect("unknown", solution.trafficAction("GREEN"));
  expect("unknown", solution.trafficAction(""));
});
