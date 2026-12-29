import { TreeNode } from "./models";

export class Solution {
  buildTree(inorder: number[], postorder: number[]): TreeNode | null {
    const positions: Map<number, number> = new Map<number, number>();
    for (let index = 0; index < inorder.length; index++) {
      positions.set(inorder[index], index);
    }
    return this.build(postorder, positions, 0, inorder.length, postorder.length);
  }

  private build(postorder: number[], positions: Map<number, number>, start: number, end: number, postEnd: number): TreeNode | null {
    if (start >= end) {
      return null;
    }
    const value: number = postorder[postEnd - 1];
    const middle: number = (positions.get(value) ?? 0);
    const left: TreeNode | null = this.build(postorder, positions, start, middle, postEnd - (end - middle));
    const right: TreeNode | null = this.build(postorder, positions, middle + 1, end, postEnd - 1);
    return new TreeNode(value, left, right);
  }
}
