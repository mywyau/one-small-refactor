import { TreeNode } from "./models";

export class Solution {
  flatten(root: TreeNode | null): void {
    let current: TreeNode | null = root;
    while (current !== null) {
      if (current.left !== null) {
        let last: TreeNode | null = current.left;
        while (last.right !== null) {
          last = last.right;
        }
        last.right = current.right;
        current.right = current.left;
        current.left = null;
      }
      current = current.right;
    }
  }
}
