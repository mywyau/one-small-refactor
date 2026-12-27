export class Solution {
  topKFrequent(nums: number[], k: number): number[] {
    const frequencies = new Map<number, number>();
    for (const value of nums) {
      frequencies.set(value, (frequencies.get(value) ?? 0) + 1);
    }

    const buckets = Array.from({ length: nums.length + 1 }, (): number[] => []);
    for (const [value, count] of frequencies) {
      buckets[count].push(value);
    }

    const result: number[] = [];
    for (let count = nums.length; count > 0 && result.length < k; count--) {
      for (const value of buckets[count]) {
        result.push(value);
        if (result.length === k) {
          break;
        }
      }
    }
    return result;
  }
}
