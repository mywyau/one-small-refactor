export class Solution {
  bubbleSort(nums: number[]): void {
    for (let end = nums.length - 1; end > 0; end--) {
      let swapped = false;
      for (let index = 0; index < end; index++) {
        if (nums[index] > nums[index + 1]) {
          const value = nums[index];
          nums[index] = nums[index + 1];
          nums[index + 1] = value;
          swapped = true;
        }
      }
      if (!swapped) break;
    }
  }
}
