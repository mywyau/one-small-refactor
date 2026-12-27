export class Solution {
  reverse(x: number): number {
    let remaining: number = x;
    let result: number = 0;
    while (remaining !== 0) {
      const digit: number = remaining % 10;
      remaining = Math.trunc(remaining / 10);
      if (result > 214748364 || result === 214748364 && digit > 7) {
        return 0;
      }
      if (result < -214748364 || result === -214748364 && digit < -8) {
        return 0;
      }
      result = result * 10 + digit;
    }
    return result;
  }
}
