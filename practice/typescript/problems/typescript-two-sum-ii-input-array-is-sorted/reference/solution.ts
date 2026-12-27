export class Solution {
  twoSum(numbers: number[], target: number): number[] {
    let left: number = 0;
    let right: number = numbers.length - 1;
    while (left < right) {
      const total: number = numbers[left] + numbers[right];
      if (total === target) {
        return [left + 1, right + 1];
      }
      if (total < target) {
        left += 1;
      } else {
        right -= 1;
      }
    }
    return [];
  }
}
