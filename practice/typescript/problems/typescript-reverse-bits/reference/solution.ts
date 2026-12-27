export class Solution {
  reverseBits(n: number): number {
    let bits: number = n;
    let reversed: number = 0;
    for (let index = 0; index < 32; index++) {
      reversed = reversed << 1 | bits & 1;
      bits = (bits >>> 1);
    }
    return (reversed >>> 0);
  }
}
