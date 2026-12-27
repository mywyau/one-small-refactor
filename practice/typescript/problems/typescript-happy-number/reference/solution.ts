export class Solution {
  isHappy(n: number): boolean {
    let slow: number = n;
    let fast: number = this.digitSquareSum(n);
    while (slow !== fast) {
      slow = this.digitSquareSum(slow);
      fast = this.digitSquareSum(this.digitSquareSum(fast));
    }
    return slow === 1;
  }

  private digitSquareSum(n: number): number {
    let remaining: number = n;
    let total: number = 0;
    while (remaining > 0) {
      const digit: number = remaining % 10;
      total += digit * digit;
      remaining = Math.trunc(remaining / 10);
    }
    return total;
  }
}
