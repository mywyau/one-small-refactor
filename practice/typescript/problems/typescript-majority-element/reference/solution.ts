export class Solution {
  majorityElement(nums: number[]): number {
    let candidate: number = nums[0];
    let balance: number = 0;
    for (const value of nums) {
      if (balance === 0) {
        candidate = value;
      }
      if (value === candidate) {
        balance += 1;
      } else {
        balance -= 1;
      }
    }
    return candidate;
  }
}
