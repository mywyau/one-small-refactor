export class Solution {
  findTargetSumWays(nums: number[], target: number): number {
    let total: number = 0;
    for (const value of nums) {
      total += value;
    }
    if (target < -total || target > total || (total + target) % 2 !== 0) {
      return 0;
    }
    const positiveSum: number = Math.trunc((total + target) / 2);
    const ways: number[] = new Array<number>(positiveSum + 1).fill(0);
    ways[0] = 1;
    for (const value of nums) {
      for (let subtotal = positiveSum; subtotal > value - 1; subtotal--) {
        ways[subtotal] += ways[subtotal - value];
      }
    }
    return ways[positiveSum];
  }
}
