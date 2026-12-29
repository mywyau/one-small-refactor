export class Solution {
  containsNearbyDuplicate(nums: number[], k: number): boolean {
    const positions: Map<number, number> = new Map<number, number>();
    for (let index = 0; index < nums.length; index++) {
      const previous: number = (positions.get(nums[index]) ?? 0);
      if (previous > 0 && index + 1 - previous <= k) {
        return true;
      }
      positions.set(nums[index], index + 1);
    }
    return false;
  }
}
