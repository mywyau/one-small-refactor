export class Solution {
  reverseWords(s: string): string {
    const wordsFound: string[] = s.trim().split(/ +/);
    const reversedWords: string[] = [];
    for (let index = wordsFound.length - 1; index > -1; index--) {
      reversedWords.push(wordsFound[index]);
    }
    return reversedWords.join(" ");
  }
}
