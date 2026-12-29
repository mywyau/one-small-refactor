export class Solution {
  removeDuplicates(nums: number[]): number {
    let written: number = 0;
    for (const value of nums) {
      if (written === 0 || value !== nums[written - 1]) {
        nums[written] = value;
        written += 1;
      }
    }
    return written;
  }
}
