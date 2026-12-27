import { TreeNode } from "./models";

export class Solution {
  lowestCommonAncestor(root: TreeNode | null, p: TreeNode | null, q: TreeNode | null): TreeNode | null {
    if (p === null || q === null) {
      return null;
    }
    const low: number = Math.min(p.val, q.val);
    const high: number = Math.max(p.val, q.val);
    let current: TreeNode | null = root;
    while (current !== null) {
      if (current.val < low) {
        current = current.right;
      } else if (current.val > high) {
        current = current.left;
      } else {
        return current;
      }
    }
    return null;
  }
}
