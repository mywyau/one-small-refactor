export class Solution {
  removeElement(nums: number[], target: number): number {
    let written: number = 0;
    for (const value of nums) {
      if (value !== target) {
        nums[written] = value;
        written += 1;
      }
    }
    return written;
  }
}
