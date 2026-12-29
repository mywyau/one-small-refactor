export class Solution {
  removeDuplicates(nums: number[]): number {
    let written: number = 0;
    for (const value of nums) {
      if (written < 2 || value !== nums[written - 2]) {
        nums[written] = value;
        written += 1;
      }
    }
    return written;
  }
}
