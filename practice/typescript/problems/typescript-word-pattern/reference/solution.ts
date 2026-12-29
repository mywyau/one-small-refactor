export class Solution {
  wordPattern(pattern: string, s: string): boolean {
    const wordsFound: string[] = s.split(/ +/);
    if (pattern.length !== wordsFound.length) {
      return false;
    }
    const letters: number[] = new Array<number>(26).fill(0);
    const positions: Map<string, number> = new Map<string, number>();
    for (let index = 0; index < pattern.length; index++) {
      const letter: number = pattern[index].charCodeAt(0) - "a".charCodeAt(0);
      const word: string = wordsFound[index];
      if (letters[letter] !== (positions.get(word) ?? 0)) {
        return false;
      }
      letters[letter] = index + 1;
      positions.set(word, index + 1);
    }
    return true;
  }
}
