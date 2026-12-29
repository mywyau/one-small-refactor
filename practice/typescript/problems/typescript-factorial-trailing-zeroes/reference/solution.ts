export class Solution {
  trailingZeroes(n: number): number {
    let remaining: number = n;
    let zeros: number = 0;
    while (remaining >= 5) {
      remaining = Math.trunc(remaining / 5);
      zeros += remaining;
    }
    return zeros;
  }
}
