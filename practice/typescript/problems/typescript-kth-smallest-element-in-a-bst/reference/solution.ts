import { TreeNode } from "./models";

export class Solution {
  kthSmallest(root: TreeNode | null, k: number): number {
    const remaining: number[] = [k];
    const result: TreeNode | null = this.selectNode(root, remaining);
    if (result === null) {
      return 0;
    }
    return result.val;
  }

  private selectNode(root: TreeNode | null, remaining: number[]): TreeNode | null {
    if (root === null) {
      return null;
    }
    const left: TreeNode | null = this.selectNode(root.left, remaining);
    if (left !== null) {
      return left;
    }
    remaining[0] -= 1;
    if (remaining[0] === 0) {
      return root;
    }
    return this.selectNode(root.right, remaining);
  }
}
