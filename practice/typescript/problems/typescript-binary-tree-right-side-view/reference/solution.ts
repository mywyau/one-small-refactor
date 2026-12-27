import { TreeNode } from "./models";

export class Solution {
  rightSideView(root: TreeNode | null): number[] {
    return this.collect(root, 0, []);
  }

  private collect(root: TreeNode | null, depth: number, resultInput: number[]): number[] {
    let result: number[] = resultInput;
    if (root === null) {
      return result;
    }
    if (depth === result.length) {
      result.push(root.val);
    }
    result = this.collect(root.right, depth + 1, result);
    return this.collect(root.left, depth + 1, result);
  }
}
