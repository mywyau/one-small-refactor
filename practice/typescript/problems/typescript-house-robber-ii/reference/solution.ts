export class Solution {
  rob(nums: number[]): number {
    if (nums.length === 0) {
      return 0;
    }
    if (nums.length === 1) {
      return nums[0];
    }
    return Math.max(this.robRange(nums, 0, nums.length - 1), this.robRange(nums, 1, nums.length));
  }

  private robRange(nums: number[], start: number, end: number): number {
    let twoBack: number = 0;
    let oneBack: number = 0;
    for (let house = start; house < end; house++) {
      const best: number = Math.max(oneBack, twoBack + nums[house]);
      twoBack = oneBack;
      oneBack = best;
    }
    return oneBack;
  }
}
