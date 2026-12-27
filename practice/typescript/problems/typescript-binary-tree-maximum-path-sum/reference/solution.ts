import { TreeNode } from "./models";

export class Solution {
  maxPathSum(root: TreeNode | null): number {
    if (root === null) {
      return 0;
    }
    const best: number[] = [root.val];
    this.maxBranch(root, best);
    return best[0];
  }

  private maxBranch(root: TreeNode | null, best: number[]): number {
    if (root === null) {
      return 0;
    }
    const left: number = Math.max(0, this.maxBranch(root.left, best));
    const right: number = Math.max(0, this.maxBranch(root.right, best));
    best[0] = Math.max(best[0], left + root.val + right);
    return root.val + Math.max(left, right);
  }
}
