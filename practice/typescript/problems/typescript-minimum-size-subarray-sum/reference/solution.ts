export class Solution {
  minSubArrayLen(target: number, nums: number[]): number {
    let best: number = nums.length + 1;
    let left: number = 0;
    let total: number = 0;
    for (let right = 0; right < nums.length; right++) {
      total += nums[right];
      while (total >= target) {
        best = Math.min(best, right - left + 1);
        total -= nums[left];
        left += 1;
      }
    }
    if (best > nums.length) {
      return 0;
    }
    return best;
  }
}
