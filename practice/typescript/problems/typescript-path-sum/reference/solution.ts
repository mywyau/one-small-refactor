import { TreeNode } from "./models";

export class Solution {
  hasPathSum(root: TreeNode | null, targetSum: number): boolean {
    if (root === null) {
      return false;
    }
    const remaining: number = targetSum - root.val;
    if (root.left === null && root.right === null) {
      return remaining === 0;
    }
    return this.hasPathSum(root.left, remaining) || this.hasPathSum(root.right, remaining);
  }
}
