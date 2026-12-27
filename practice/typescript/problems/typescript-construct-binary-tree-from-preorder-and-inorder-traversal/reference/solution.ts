import { TreeNode } from "./models";

export class Solution {
  buildTree(preorder: number[], inorder: number[]): TreeNode | null {
    const positions: Map<number, number> = new Map<number, number>();
    for (let index = 0; index < inorder.length; index++) {
      positions.set(inorder[index], index);
    }
    return this.build(preorder, positions, 0, 0, inorder.length);
  }

  private build(preorder: number[], positions: Map<number, number>, start: number, left: number, right: number): TreeNode | null {
    if (left >= right) {
      return null;
    }
    const value: number = preorder[start];
    const index: number = (positions.get(value) ?? 0);
    const root: TreeNode | null = new TreeNode(value);
    root.left = this.build(preorder, positions, start + 1, left, index);
    root.right = this.build(preorder, positions, start + 1 + index - left, index + 1, right);
    return root;
  }
}
