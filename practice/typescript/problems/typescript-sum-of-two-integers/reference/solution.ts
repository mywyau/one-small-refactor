export class Solution {
  getSum(a: number, b: number): number {
    let sumValue: number = a;
    let carry: number = b;
    while (carry !== 0) {
      const carryBits: number = (sumValue & carry) << 1;
      sumValue ^= carry;
      carry = carryBits;
    }
    return (sumValue | 0);
  }
}
