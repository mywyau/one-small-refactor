export class Solution {
  isSubsequence(s: string, t: string): boolean {
    let matched: number = 0;
    for (let index = 0; index < t.length; index++) {
      if (matched < s.length && s[matched] === t[index]) {
        matched += 1;
      }
    }
    return matched === s.length;
  }
}
