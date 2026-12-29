export class Solution {
  longestCommonPrefix(strs: string[]): string {
    let shortest: number = strs[0].length;
    for (const word of strs) {
      const limit: number = Math.min(shortest, word.length);
      let shared: number = 0;
      while (shared < limit && strs[0][shared] === word[shared]) {
        shared += 1;
      }
      shortest = shared;
    }
    return strs[0].slice(0, shortest);
  }
}
