import { TreeNode } from "./models";

export class Solution {
  isValidBst(root: TreeNode | null): boolean {
    return this.withinBounds(root, -2147483649, 2147483648);
  }

  private withinBounds(root: TreeNode | null, lower: number, upper: number): boolean {
    if (root === null) {
      return true;
    }
    const value: number = root.val;
    return lower < value && value < upper && this.withinBounds(root.left, lower, value) && this.withinBounds(root.right, value, upper);
  }
}
