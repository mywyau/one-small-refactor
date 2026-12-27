export class Solution {
  longestPalindrome(s: string): string {
    let bestStart: number = 0;
    let bestLength: number = 0;
    for (let center = 0; center < s.length; center++) {
      const odd: number = this.palindromeLength(s, center, center);
      const even: number = this.palindromeLength(s, center, center + 1);
      const length: number = Math.max(odd, even);
      if (length > bestLength) {
        bestStart = center - Math.trunc((length - 1) / 2);
        bestLength = length;
      }
    }
    return s.slice(bestStart, bestStart + bestLength);
  }

  private palindromeLength(s: string, first: number, last: number): number {
    let left: number = first;
    let right: number = last;
    while (left >= 0 && right < s.length && s[left] === s[right]) {
      left -= 1;
      right += 1;
    }
    return right - left - 1;
  }
}
