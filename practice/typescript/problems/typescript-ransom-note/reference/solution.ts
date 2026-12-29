export class Solution {
  canConstruct(ransomNote: string, magazine: string): boolean {
    const counts: number[] = new Array<number>(26).fill(0);
    const a: number = "a".charCodeAt(0);
    for (let index = 0; index < magazine.length; index++) {
      counts[magazine[index].charCodeAt(0) - a] += 1;
    }
    for (let index = 0; index < ransomNote.length; index++) {
      const letter: number = ransomNote[index].charCodeAt(0) - a;
      if (counts[letter] === 0) {
        return false;
      }
      counts[letter] -= 1;
    }
    return true;
  }
}
