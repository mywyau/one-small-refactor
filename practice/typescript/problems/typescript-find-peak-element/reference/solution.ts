export class Solution {
  findPeakElement(nums: number[]): number {
    let left: number = 0;
    let right: number = nums.length - 1;
    while (left < right) {
      const middle: number = left + Math.trunc((right - left) / 2);
      if (nums[middle] < nums[middle + 1]) {
        left = middle + 1;
      } else {
        right = middle;
      }
    }
    return left;
  }
}
