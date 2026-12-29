import { TreeNode } from "./models";

export class Solution {
  zigzagLevelOrder(root: TreeNode | null): number[][] {
    const result: number[][] = [];
    const queue: (TreeNode | null)[] = [];
    if (root !== null) {
      queue.push(root);
    }
    let read: number = 0;
    let forward: boolean = true;
    while (read < queue.length) {
      const end: number = queue.length;
      const width: number = end - read;
      const values: number[] = new Array<number>(width).fill(0);
      for (let index = 0; index < width; index++) {
        const current: TreeNode | null = queue[read];
        read += 1;
        if (current !== null) {
          if (forward) {
            values[index] = current.val;
          } else {
            values[width - 1 - index] = current.val;
          }
          if (current.left !== null) {
            queue.push(current.left);
          }
          if (current.right !== null) {
            queue.push(current.right);
          }
        }
      }
      const level: number[] = [];
      for (const value of values) {
        level.push(value);
      }
      result.push(level);
      forward = !forward;
    }
    return result;
  }
}
