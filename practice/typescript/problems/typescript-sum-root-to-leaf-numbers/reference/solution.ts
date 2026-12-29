import { TreeNode } from "./models";

export class Solution {
  sumNumbers(root: TreeNode | null): number {
    return this.sumPaths(root, 0);
  }

  private sumPaths(root: TreeNode | null, prefixValue: number): number {
    if (root === null) {
      return 0;
    }
    const value: number = 10 * prefixValue + root.val;
    if (root.left === null && root.right === null) {
      return value;
    }
    return this.sumPaths(root.left, value) + this.sumPaths(root.right, value);
  }
}
