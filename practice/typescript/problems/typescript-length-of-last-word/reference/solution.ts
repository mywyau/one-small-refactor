export class Solution {
  lengthOfLastWord(s: string): number {
    let index: number = s.length - 1;
    while (index >= 0 && (s[index] === " ")) {
      index -= 1;
    }
    const end: number = index;
    while (index >= 0 && !(s[index] === " ")) {
      index -= 1;
    }
    return end - index;
  }
}
