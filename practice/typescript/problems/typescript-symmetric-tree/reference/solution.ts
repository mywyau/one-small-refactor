import { TreeNode } from "./models";

export class Solution {
  isSymmetric(root: TreeNode | null): boolean {
    return root === null || this.mirror(root.left, root.right);
  }

  private mirror(left: TreeNode | null, right: TreeNode | null): boolean {
    if (left === null || right === null) {
      return left === right;
    }
    return left.val === right.val && this.mirror(left.left, right.right) && this.mirror(left.right, right.left);
  }
}
