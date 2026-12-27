export class Solution {
  myPow(x: number, n: number): number {
    let factor: number = x;
    let exponent: number = n;
    if (exponent < 0) {
      factor = 1.0 / factor;
      exponent = -exponent;
    }
    let result: number = 1.0;
    while (exponent > 0) {
      if (exponent % 2 === 1) {
        result *= factor;
      }
      exponent = Math.trunc(exponent / 2);
      factor *= factor;
    }
    return result;
  }
}
