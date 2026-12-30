export class Solution {
  selectionSort(nums: number[]): void {
    for (let start = 0; start < nums.length - 1; start++) {
      let minimum = start;
      for (let index = start + 1; index < nums.length; index++) {
        if (nums[index] < nums[minimum]) minimum = index;
      }
      if (minimum !== start) {
        const value = nums[start];
        nums[start] = nums[minimum];
        nums[minimum] = value;
      }
    }
  }
}
