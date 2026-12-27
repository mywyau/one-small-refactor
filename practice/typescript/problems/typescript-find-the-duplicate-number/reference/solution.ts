export class Solution {
  findDuplicate(nums: number[]): number {
    let slow: number = nums[0];
    let fast: number = nums[nums[0]];
    while (slow !== fast) {
      slow = nums[slow];
      fast = nums[nums[fast]];
    }
    let entrance: number = 0;
    while (entrance !== slow) {
      entrance = nums[entrance];
      slow = nums[slow];
    }
    return entrance;
  }
}
