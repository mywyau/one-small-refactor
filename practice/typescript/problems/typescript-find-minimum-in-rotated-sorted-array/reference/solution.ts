export class Solution {
  findMin(nums: number[]): number {
    let low: number = 0;
    let high: number = nums.length - 1;
    while (low < high) {
      const mid: number = low + Math.trunc((high - low) / 2);
      if (nums[mid] > nums[high]) {
        low = mid + 1;
      } else {
        high = mid;
      }
    }
    return nums[low];
  }
}
