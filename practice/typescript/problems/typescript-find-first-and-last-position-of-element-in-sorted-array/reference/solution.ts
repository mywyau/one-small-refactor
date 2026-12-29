export class Solution {
  searchRange(nums: number[], target: number): number[] {
    const first: number = this.boundary(nums, target, false);
    if (first === nums.length || nums[first] !== target) {
      return [-1, -1];
    }
    return [first, this.boundary(nums, target, true) - 1];
  }

  private boundary(nums: number[], target: number, afterEqual: boolean): number {
    let left: number = 0;
    let right: number = nums.length;
    while (left < right) {
      const middle: number = left + Math.trunc((right - left) / 2);
      if (nums[middle] < target || afterEqual && nums[middle] === target) {
        left = middle + 1;
      } else {
        right = middle;
      }
    }
    return left;
  }
}
