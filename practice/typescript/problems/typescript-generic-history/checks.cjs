const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { History } = require("./solution.js");

test("each history keeps its own entries in insertion order", () => {
  const events = new History();
  const scores = new History();
  expect(0, events.size());
  expect(0, scores.size());

  events.add("opened");
  scores.add(7);
  events.add("saved");
  events.add("saved");
  scores.add(-2);

  expect("opened", events.get(0));
  expect("saved", events.get(1));
  expect("saved", events.get(2));
  expect(7, scores.get(0));
  expect(-2, scores.get(1));
  expect(3, events.size());
  expect(2, scores.size());
});
