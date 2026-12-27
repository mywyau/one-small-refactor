export class Solution {
  search(nums: number[], target: number): number {
    let low: number = 0;
    let high: number = nums.length - 1;
    while (low <= high) {
      const mid: number = low + Math.trunc((high - low) / 2);
      if (nums[mid] === target) {
        return mid;
      }
      if (nums[low] <= nums[mid]) {
        if (nums[low] <= target && target < nums[mid]) {
          high = mid - 1;
        } else {
          low = mid + 1;
        }
      } else if (nums[mid] < target && target <= nums[high]) {
        low = mid + 1;
      } else {
        high = mid - 1;
      }
    }
    return -1;
  }
}
