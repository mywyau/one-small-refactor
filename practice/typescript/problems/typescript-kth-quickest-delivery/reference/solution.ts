export class Solution {
  kthFastest(times: number[], k: number): number {
    const values: number[] = times.slice();
    values.sort((a, b) => a - b);
    return values[k - 1];
  }
}
