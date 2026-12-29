export class Solution {
  searchInsert(nums: number[], target: number): number {
    let left: number = 0;
    let right: number = nums.length;
    while (left < right) {
      const middle: number = left + Math.trunc((right - left) / 2);
      if (nums[middle] < target) {
        left = middle + 1;
      } else {
        right = middle;
      }
    }
    return left;
  }
}
