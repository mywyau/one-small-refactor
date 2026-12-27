export class Solution {
  canJump(nums: number[]): boolean {
    let furthest: number = 0;
    for (let index = 0; index < nums.length; index++) {
      if (index > furthest) {
        return false;
      }
      furthest = Math.max(furthest, index + nums[index]);
    }
    return true;
  }
}
