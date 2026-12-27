export class Solution {
  maxCoins(nums: number[]): number {
    const balloons: number[] = new Array<number>(nums.length + 2).fill(0);
    balloons[0] = 1;
    balloons[balloons.length - 1] = 1;
    for (let i = 0; i < nums.length; i++) {
      balloons[i + 1] = nums[i];
    }
    const best: number[][] = Array.from({ length: balloons.length }, () => new Array<number>(balloons.length).fill(0));
    for (let gap = 2; gap < balloons.length; gap++) {
      for (let left = 0; left < balloons.length - gap; left++) {
        const right: number = left + gap;
        for (let last = left + 1; last < right; last++) {
          const coins: number = balloons[left] * balloons[last] * balloons[right];
          const total: number = best[left][last] + coins + best[last][right];
          best[left][right] = Math.max(best[left][right], total);
        }
      }
    }
    return best[0][balloons.length - 1];
  }
}
