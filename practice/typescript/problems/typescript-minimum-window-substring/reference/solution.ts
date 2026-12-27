export class Solution {
  minWindow(s: string, t: string): string {
    if (t.length === 0 || s.length < t.length) {
      return "";
    }
    const required: number[] = new Array<number>(128).fill(0);
    for (let index = 0; index < t.length; index++) {
      required[t[index].charCodeAt(0)] += 1;
    }
    let missing: number = t.length;
    let left: number = 0;
    let bestStart: number = 0;
    let bestLength: number = s.length + 1;
    for (let right = 0; right < s.length; right++) {
      const incoming: number = s[right].charCodeAt(0);
      if (required[incoming] > 0) {
        missing -= 1;
      }
      required[incoming] -= 1;
      while (missing === 0) {
        if (right - left + 1 < bestLength) {
          bestStart = left;
          bestLength = right - left + 1;
        }
        const outgoing: number = s[left].charCodeAt(0);
        left += 1;
        required[outgoing] += 1;
        if (required[outgoing] > 0) {
          missing += 1;
        }
      }
    }
    if (bestLength > s.length) {
      return "";
    }
    return s.slice(bestStart, bestStart + bestLength);
  }
}
