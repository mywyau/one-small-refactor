import { TreeNode } from "./models";

export class Solution {
  countNodes(root: TreeNode | null): number {
    if (root === null) {
      return 0;
    }
    let left: TreeNode | null = root;
    let right: TreeNode | null = root;
    let leftDepth: number = 0;
    let rightDepth: number = 0;
    while (left !== null) {
      leftDepth += 1;
      left = left.left;
    }
    while (right !== null) {
      rightDepth += 1;
      right = right.right;
    }
    if (leftDepth === rightDepth) {
      return (1 << leftDepth) - 1;
    }
    return 1 + this.countNodes(root.left) + this.countNodes(root.right);
  }
}
