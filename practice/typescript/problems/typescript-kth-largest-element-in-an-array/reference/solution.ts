export class Solution {
  findKthLargest(nums: number[], k: number): number {
    const sortedValues: number[] = nums.slice();
    sortedValues.sort((a, b) => a - b);
    return sortedValues[sortedValues.length - k];
  }
}
