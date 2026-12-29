export class Solution {
  isPalindrome(x: number): boolean {
    if (x < 0 || x !== 0 && x % 10 === 0) {
      return false;
    }
    let remaining: number = x;
    let reversedHalf: number = 0;
    while (remaining > reversedHalf) {
      reversedHalf = reversedHalf * 10 + remaining % 10;
      remaining = Math.trunc(remaining / 10);
    }
    return remaining === reversedHalf || remaining === Math.trunc(reversedHalf / 10);
  }
}
