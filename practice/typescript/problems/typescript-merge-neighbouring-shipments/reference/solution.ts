export class Solution {
  minimumMergeCost(weights: number[]): number {
    const count: number = weights.length;
    if (count < 2) {
      return 0;
    }
    const prefixSums: number[] = new Array<number>(count + 1).fill(0);
    for (let index = 0; index < count; index++) {
      prefixSums[index + 1] = prefixSums[index] + weights[index];
    }
    const costs: number[][] = Array.from({ length: count }, () => new Array<number>(count).fill(0));
    for (let length = 2; length < count + 1; length++) {
      for (let left = 0; left < count - length + 1; left++) {
        const right: number = left + length - 1;
        const weight: number = prefixSums[right + 1] - prefixSums[left];
        let best: number = 2147483647;
        for (let split = left; split < right; split++) {
          best = Math.min(best, costs[left][split] + costs[split + 1][right] + weight);
        }
        costs[left][right] = best;
      }
    }
    return costs[0][count - 1];
  }
}
