export class Solution {
  summaryRanges(nums: number[]): string[] {
    const result: string[] = [];
    let start: number = 0;
    while (start < nums.length) {
      let end: number = start;
      while (end + 1 < nums.length && nums[end + 1] === nums[end] + 1) {
        end += 1;
      }
      let value: string = String(nums[start]);
      if (end > start) {
        value = value + "->" + String(nums[end]);
      }
      result.push(value);
      start = end + 1;
    }
    return result;
  }
}
