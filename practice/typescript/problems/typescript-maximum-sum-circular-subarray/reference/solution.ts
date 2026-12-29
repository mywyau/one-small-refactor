export class Solution {
  maxSubarraySumCircular(nums: number[]): number {
    let maxEnding: number = nums[0];
    let minEnding: number = nums[0];
    let largest: number = nums[0];
    let smallest: number = nums[0];
    let total: number = nums[0];
    for (let index = 1; index < nums.length; index++) {
      const value: number = nums[index];
      maxEnding = Math.max(value, maxEnding + value);
      minEnding = Math.min(value, minEnding + value);
      largest = Math.max(largest, maxEnding);
      smallest = Math.min(smallest, minEnding);
      total += value;
    }
    if (largest <= 0) {
      return largest;
    }
    return Math.max(largest, total - smallest);
  }
}
