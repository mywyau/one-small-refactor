export class Solution {
  insertionSort(nums: number[]): void {
    for (let index = 1; index < nums.length; index++) {
      const value = nums[index];
      let position = index;
      while (position > 0 && nums[position - 1] > value) {
        nums[position] = nums[position - 1];
        position--;
      }
      nums[position] = value;
    }
  }
}
