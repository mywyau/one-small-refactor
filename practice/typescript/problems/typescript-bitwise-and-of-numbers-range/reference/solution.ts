export class Solution {
  rangeBitwiseAnd(left: number, right: number): number {
    let low: number = left;
    let high: number = right;
    let shifted: number = 0;
    while (low !== high) {
      low = low >> 1;
      high = high >> 1;
      shifted += 1;
    }
    return low << shifted;
  }
}
