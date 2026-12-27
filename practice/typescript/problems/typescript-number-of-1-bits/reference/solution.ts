export class Solution {
  hammingWeight(n: number): number {
    let bits: number = n;
    let count: number = 0;
    while (bits !== 0) {
      bits &= bits - 1;
      count += 1;
    }
    return count;
  }
}
