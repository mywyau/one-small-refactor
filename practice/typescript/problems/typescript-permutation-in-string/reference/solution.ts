export class Solution {
  checkInclusion(s1: string, s2: string): boolean {
    const width: number = s1.length;
    if (width > s2.length) {
      return false;
    }
    if (width === 0) {
      return true;
    }
    const difference: number[] = new Array<number>(26).fill(0);
    for (let i = 0; i < width; i++) {
      const index: number = s1[i].charCodeAt(0) - "a".charCodeAt(0);
      difference[index] += 1;
    }
    for (let right = 0; right < s2.length; right++) {
      const incoming: number = s2[right].charCodeAt(0) - "a".charCodeAt(0);
      difference[incoming] -= 1;
      if (right >= width) {
        const outgoing: number = s2[right - width].charCodeAt(0) - "a".charCodeAt(0);
        difference[outgoing] += 1;
      }
      if (right + 1 >= width && this.allZero(difference)) {
        return true;
      }
    }
    return false;
  }

  private allZero(counts: number[]): boolean {
    for (const count of counts) {
      if (count !== 0) {
        return false;
      }
    }
    return true;
  }
}
