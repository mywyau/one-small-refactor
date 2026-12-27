export class Solution {
  numDistinct(s: string, t: string): number {
    const ways: number[] = new Array<number>(t.length + 1).fill(0);
    ways[0] = 1;
    for (let source = 0; source < s.length; source++) {
      for (let chosen = t.length; chosen > 0; chosen--) {
        if (s[source] === t[chosen - 1]) {
          ways[chosen] += ways[chosen - 1];
        }
      }
    }
    return ways[t.length];
  }
}
