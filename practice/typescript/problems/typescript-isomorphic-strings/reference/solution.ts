export class Solution {
  isIsomorphic(s: string, t: string): boolean {
    if (s.length !== t.length) {
      return false;
    }
    const left: number[] = new Array<number>(128).fill(0);
    const right: number[] = new Array<number>(128).fill(0);
    for (let index = 0; index < s.length; index++) {
      const first: number = s[index].charCodeAt(0);
      const second: number = t[index].charCodeAt(0);
      if (left[first] !== right[second]) {
        return false;
      }
      left[first] = index + 1;
      right[second] = index + 1;
    }
    return true;
  }
}
