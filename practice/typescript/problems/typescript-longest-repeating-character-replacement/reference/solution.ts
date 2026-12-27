export class Solution {
  characterReplacement(s: string, k: number): number {
    const counts: number[] = new Array<number>(26).fill(0);
    let left: number = 0;
    let mostFrequent: number = 0;
    let best: number = 0;
    for (let right = 0; right < s.length; right++) {
      const incoming: number = s[right].charCodeAt(0) - "A".charCodeAt(0);
      counts[incoming] += 1;
      mostFrequent = Math.max(mostFrequent, counts[incoming]);
      while (right - left + 1 - mostFrequent > k) {
        const outgoing: number = s[left].charCodeAt(0) - "A".charCodeAt(0);
        counts[outgoing] -= 1;
        left += 1;
      }
      best = Math.max(best, right - left + 1);
    }
    return best;
  }
}
