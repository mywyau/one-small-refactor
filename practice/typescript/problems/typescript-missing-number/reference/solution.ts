export class Solution {
  missingNumber(nums: number[]): number {
    let missing: number = nums.length;
    for (let index = 0; index < nums.length; index++) {
      missing ^= index ^ nums[index];
    }
    return missing;
  }
}
