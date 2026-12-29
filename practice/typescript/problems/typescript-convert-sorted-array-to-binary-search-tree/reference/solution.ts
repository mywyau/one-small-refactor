import { TreeNode } from "./models";

export class Solution {
  sortedArrayToBST(nums: number[]): TreeNode | null {
    return this.build(nums, 0, nums.length);
  }

  private build(nums: number[], start: number, end: number): TreeNode | null {
    if (start >= end) {
      return null;
    }
    const middle: number = start + Math.trunc((end - start) / 2);
    return new TreeNode(nums[middle], this.build(nums, start, middle), this.build(nums, middle + 1, end));
  }
}
