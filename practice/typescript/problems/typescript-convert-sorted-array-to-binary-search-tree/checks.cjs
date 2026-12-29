const { test } = require("node:test");
const { expect, tree } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");


function checkBalanced(expected, root) {
  const values = [];
  function height(node) {
    if (node === null) return 0;
    const left = height(node.left);
    values.push(node.val);
    const right = height(node.right);
    expect(true, Math.abs(left - right) <= 1);
    return 1 + Math.max(left, right);
  }
  height(root);
  expect(expected, values);
}

test("examples and edge cases", () => {
  const solution = new Solution();
  const input1 = [-7, -1, 2, 5, 9, 11, 20];
  checkBalanced(input1, solution.sortedArrayToBST(input1));
  const input2 = [1, 3];
  checkBalanced(input2, solution.sortedArrayToBST(input2));
  const input3 = [5];
  checkBalanced(input3, solution.sortedArrayToBST(input3));
  const input4 = [];
  checkBalanced(input4, solution.sortedArrayToBST(input4));
});
