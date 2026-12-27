import { TreeNode } from "./models";

export class Solution {
  diameterOfBinaryTree(root: TreeNode | null): number {
    const longest: number[] = new Array<number>(1).fill(0);
    this.height(root, longest);
    return longest[0];
  }

  private height(root: TreeNode | null, longest: number[]): number {
    if (root === null) {
      return 0;
    }
    const left: number = this.height(root.left, longest);
    const right: number = this.height(root.right, longest);
    longest[0] = Math.max(longest[0], left + right);
    return 1 + Math.max(left, right);
  }
}
