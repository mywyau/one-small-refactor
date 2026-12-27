import { TreeNode } from "./models";

export class Solution {
  isSubtree(root: TreeNode | null, subRoot: TreeNode | null): boolean {
    if (subRoot === null) {
      return true;
    }
    if (root === null) {
      return false;
    }
    return this.sameTree(root, subRoot) || this.isSubtree(root.left, subRoot) || this.isSubtree(root.right, subRoot);
  }

  private sameTree(first: TreeNode | null, second: TreeNode | null): boolean {
    if (first === null || second === null) {
      return first === second;
    }
    return first.val === second.val && this.sameTree(first.left, second.left) && this.sameTree(first.right, second.right);
  }
}
