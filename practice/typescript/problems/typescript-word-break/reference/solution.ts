export class Solution {
  wordBreak(s: string, wordDict: string[]): boolean {
    const reachable: boolean[] = new Array<boolean>(s.length + 1).fill(false);
    reachable[0] = true;
    for (let start = 0; start < s.length; start++) {
      if (reachable[start]) {
        for (const word of wordDict) {
          const end: number = start + word.length;
          if (end <= s.length && s.slice(start, end) === word) {
            reachable[end] = true;
          }
        }
      }
    }
    return reachable[s.length];
  }
}
