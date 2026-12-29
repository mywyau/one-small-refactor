export class Solution {
  mySqrt(x: number): number {
    let left: number = 1;
    let right: number = x;
    while (left <= right) {
      const middle: number = left + Math.trunc((right - left) / 2);
      if (middle <= Math.trunc(x / middle)) {
        left = middle + 1;
      } else {
        right = middle - 1;
      }
    }
    return right;
  }
}
