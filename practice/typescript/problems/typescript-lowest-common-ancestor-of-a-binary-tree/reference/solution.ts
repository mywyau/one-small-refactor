import { TreeNode } from "./models";

export class Solution {
  lowestCommonAncestor(root: TreeNode | null, p: TreeNode | null, q: TreeNode | null): TreeNode | null {
    if (root === null || root === p || root === q) {
      return root;
    }
    const left: TreeNode | null = this.lowestCommonAncestor(root.left, p, q);
    const right: TreeNode | null = this.lowestCommonAncestor(root.right, p, q);
    if (left !== null && right !== null) {
      return root;
    }
    if (left !== null) {
      return left;
    }
    return right;
  }
}
