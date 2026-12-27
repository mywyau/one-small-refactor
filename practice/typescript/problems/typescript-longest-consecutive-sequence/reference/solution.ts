export class Solution {
  longestConsecutive(nums: number[]): number {
    const values = new Set(nums);
    let longest = 0;
    for (const start of values) {
      if (start !== Number.MIN_SAFE_INTEGER && values.has(start - 1)) {
        continue;
      }
      let end = start;
      while (end < Number.MAX_SAFE_INTEGER && values.has(end + 1)) {
        end++;
      }
      longest = Math.max(longest, end - start + 1);
    }
    return longest;
  }
}
