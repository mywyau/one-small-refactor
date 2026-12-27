export class Solution {
  partitionLabels(s: string): number[] {
    const last: number[] = new Array<number>(26).fill(0);
    for (let index = 0; index < s.length; index++) {
      last[s[index].charCodeAt(0) - "a".charCodeAt(0)] = index;
    }
    const result: number[] = [];
    let start: number = 0;
    let end: number = 0;
    for (let index = 0; index < s.length; index++) {
      end = Math.max(end, last[s[index].charCodeAt(0) - "a".charCodeAt(0)]);
      if (end === index) {
        result.push(end - start + 1);
        start = end + 1;
      }
    }
    return result;
  }
}
