export class Solution {
  numDecodings(s: string): number {
    if (s.length === 0) {
      return 0;
    }
    let suffix: number = 1;
    let nextSuffix: number = 0;
    for (let index = s.length - 1; index > -1; index--) {
      let ways: number = 0;
      if (s[index] !== "0") {
        ways = suffix;
        if (index + 1 < s.length) {
          const second: string = s[index + 1];
          if (s[index] === "1" || s[index] === "2" && second <= "6") {
            ways += nextSuffix;
          }
        }
      }
      nextSuffix = suffix;
      suffix = ways;
    }
    return suffix;
  }
}
