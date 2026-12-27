export class Solution {
  maxProduct(nums: number[]): number {
    let smallest: number = nums[0];
    let largest: number = nums[0];
    let best: number = nums[0];
    for (let index = 1; index < nums.length; index++) {
      const value: number = nums[index];
      const withSmallest: number = smallest * value;
      const withLargest: number = largest * value;
      smallest = Math.min(value, Math.min(withSmallest, withLargest));
      largest = Math.max(value, Math.max(withSmallest, withLargest));
      best = Math.max(best, largest);
    }
    return best;
  }
}
