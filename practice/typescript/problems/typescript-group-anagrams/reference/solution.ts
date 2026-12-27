export class Solution {
  groupAnagrams(strs: string[]): string[][] {
    const groups = new Map<string, string[]>();
    for (const word of strs) {
      const key = Array.from(word).sort().join("");
      const group = groups.get(key);
      if (group === undefined) {
        groups.set(key, [word]);
      } else {
        group.push(word);
      }
    }
    return [...groups.values()];
  }
}
