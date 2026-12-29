import { TreeNode } from "./models";

export class Solution {
  getMinimumDifference(root: TreeNode | null): number {
    const state: number[] = [0, 0, 2147483647];
    this.visit(root, state);
    return state[2];
  }

  private visit(nodeValue: TreeNode | null, state: number[]): void {
    if (nodeValue === null) {
      return;
    }
    this.visit(nodeValue.left, state);
    if (state[0] === 1) {
      state[2] = Math.min(state[2], nodeValue.val - state[1]);
    }
    state[0] = 1;
    state[1] = nodeValue.val;
    this.visit(nodeValue.right, state);
  }
}
