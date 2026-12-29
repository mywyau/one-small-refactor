export class Solution {
  rotate(nums: number[], k: number): void {
    if (nums.length === 0) {
      return;
    }
    const shift: number = k % nums.length;
    this.reverseRange(nums, 0, nums.length - 1);
    this.reverseRange(nums, 0, shift - 1);
    this.reverseRange(nums, shift, nums.length - 1);
  }

  private reverseRange(nums: number[], start: number, end: number): void {
    let left: number = start;
    let right: number = end;
    while (left < right) {
      const value: number = nums[left];
      nums[left] = nums[right];
      nums[right] = value;
      left += 1;
      right -= 1;
    }
  }
}
