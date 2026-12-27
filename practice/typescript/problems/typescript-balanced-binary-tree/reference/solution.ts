import { TreeNode } from "./models";

export class Solution {
  isBalanced(root: TreeNode | null): boolean {
    return this.height(root) >= 0;
  }

  private height(root: TreeNode | null): number {
    if (root === null) {
      return 0;
    }
    const left: number = this.height(root.left);
    if (left < 0) {
      return -1;
    }
    const right: number = this.height(root.right);
    if (right < 0 || Math.abs(left - right) > 1) {
      return -1;
    }
    return 1 + Math.max(left, right);
  }
}
