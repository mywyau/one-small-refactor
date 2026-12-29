const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { QuadNode } = require("./models.js");
const { Solution } = require("./solution.js");


function quadEq(expected, actual) {
  if (expected === null || actual === null) {
    expect(expected, actual);
    return;
  }
  expect(expected.isLeaf, actual.isLeaf);
  if (expected.isLeaf) expect(expected.val, actual.val);
  for (const corner of ["topLeft", "topRight", "bottomLeft", "bottomRight"]) {
    quadEq(expected[corner], actual[corner]);
  }
}

test("examples and edge cases", () => {
  const solution = new Solution();
  quadEq(new QuadNode(false, true), solution.construct([[0]]));
  quadEq(new QuadNode(true, true), solution.construct([[1, 1], [1, 1]]));
  quadEq(new QuadNode(false, false, new QuadNode(false, true), new QuadNode(true, true), new QuadNode(true, true), new QuadNode(false, true)), solution.construct([[0, 1], [1, 0]]));
  quadEq(new QuadNode(false, false, new QuadNode(true, true), new QuadNode(false, true), new QuadNode(true, true), new QuadNode(true, true)), solution.construct([[1, 1, 0, 0], [1, 1, 0, 0], [1, 1, 1, 1], [1, 1, 1, 1]]));
});
