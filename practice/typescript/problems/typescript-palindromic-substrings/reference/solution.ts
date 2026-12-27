export class Solution {
  countSubstrings(s: string): number {
    let count: number = 0;
    for (let center = 0; center < s.length; center++) {
      count += this.expand(s, center, center);
      count += this.expand(s, center, center + 1);
    }
    return count;
  }

  private expand(s: string, first: number, last: number): number {
    let left: number = first;
    let right: number = last;
    let count: number = 0;
    while (left >= 0 && right < s.length && s[left] === s[right]) {
      count += 1;
      left -= 1;
      right += 1;
    }
    return count;
  }
}
