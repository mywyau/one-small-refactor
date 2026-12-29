const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { NextTreeNode } = require("./models.js");
const { Solution } = require("./solution.js");


function nextTree(value, left = null, right = null) {
  return new NextTreeNode(value, left, right);
}

function checkLinks(expectedRoot, result) {
  expect(true, result === expectedRoot);
  let level = result === null ? [] : [result];
  while (level.length) {
    const next = [];
    for (let index = 0; index < level.length; index++) {
      const node = level[index];
      expect(true, node.next === (level[index + 1] ?? null));
      if (node.left !== null) next.push(node.left);
      if (node.right !== null) next.push(node.right);
    }
    level = next;
  }
}

test("examples and edge cases", () => {
  const solution = new Solution();
  const input1 = nextTree(1, nextTree(2, null, nextTree(5)), nextTree(3, nextTree(6), nextTree(7)));
  checkLinks(input1, solution.connect(input1));
  const input2 = nextTree(8);
  checkLinks(input2, solution.connect(input2));
  const input3 = null;
  checkLinks(input3, solution.connect(input3));
  const input4 = nextTree(1, nextTree(2, nextTree(3), null), nextTree(4, null, nextTree(5)));
  checkLinks(input4, solution.connect(input4));
});
