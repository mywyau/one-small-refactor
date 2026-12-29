export class Solution {
  singleNumber(nums: number[]): number {
    let once: number = 0;
    let twice: number = 0;
    for (const value of nums) {
      once = (once ^ value) & ~twice;
      twice = (twice ^ value) & ~once;
    }
    return once;
  }
}
