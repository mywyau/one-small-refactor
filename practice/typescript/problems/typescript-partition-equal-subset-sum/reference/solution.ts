export class Solution {
  canPartition(nums: number[]): boolean {
    let total: number = 0;
    for (const value of nums) {
      total += value;
    }
    if (total % 2 !== 0) {
      return false;
    }
    const target: number = Math.trunc(total / 2);
    const reachable: boolean[] = new Array<boolean>(target + 1).fill(false);
    reachable[0] = true;
    for (const value of nums) {
      for (let sumValue = target; sumValue > value - 1; sumValue--) {
        reachable[sumValue] = reachable[sumValue] || reachable[sumValue - value];
      }
    }
    return reachable[target];
  }
}
