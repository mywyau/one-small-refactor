import { TreeNode } from "./models";

export class Solution {
  goodNodes(root: TreeNode | null): number {
    if (root === null) {
      return 0;
    }
    return this.countGood(root, root.val);
  }

  private countGood(root: TreeNode | null, highest: number): number {
    if (root === null) {
      return 0;
    }
    let count: number = 0;
    if (root.val >= highest) {
      count = 1;
    }
    const nextHighest: number = Math.max(highest, root.val);
    return count + this.countGood(root.left, nextHighest) + this.countGood(root.right, nextHighest);
  }
}
