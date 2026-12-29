import { TreeNode } from "./models";

export class Solution {
  averageOfLevels(root: TreeNode | null): number[] {
    const result: number[] = [];
    const queue: (TreeNode | null)[] = [];
    if (root !== null) {
      queue.push(root);
    }
    let read: number = 0;
    while (read < queue.length) {
      const end: number = queue.length;
      const width: number = end - read;
      let sumValue: number = 0.0;
      while (read < end) {
        const nodeValue: TreeNode | null = queue[read];
        read += 1;
        if (nodeValue !== null) {
          sumValue += nodeValue.val;
          if (nodeValue.left !== null) {
            queue.push(nodeValue.left);
          }
          if (nodeValue.right !== null) {
            queue.push(nodeValue.right);
          }
        }
      }
      result.push(sumValue / width);
    }
    return result;
  }
}
