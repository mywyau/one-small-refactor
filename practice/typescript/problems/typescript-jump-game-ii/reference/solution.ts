export class Solution {
  jump(nums: number[]): number {
    let jumps: number = 0;
    let boundary: number = 0;
    let furthest: number = 0;
    for (let index = 0; index < nums.length - 1; index++) {
      furthest = Math.max(furthest, index + nums[index]);
      if (index === boundary) {
        jumps += 1;
        boundary = furthest;
      }
    }
    return jumps;
  }
}
