export class Solution {
  countBits(n: number): number[] {
    const counts: number[] = new Array<number>(n + 1).fill(0);
    for (let value = 1; value < n + 1; value++) {
      counts[value] = counts[Math.trunc(value / 2)] + value % 2;
    }
    return counts;
  }
}
