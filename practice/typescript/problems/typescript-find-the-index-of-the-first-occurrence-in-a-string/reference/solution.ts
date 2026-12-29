export class Solution {
  strStr(haystack: string, needle: string): number {
    if (needle.length === 0) {
      return 0;
    }
    const fallback: number[] = new Array<number>(needle.length).fill(0);
    let matched: number = 0;
    for (let index = 1; index < needle.length; index++) {
      while (matched > 0 && needle[index] !== needle[matched]) {
        matched = fallback[matched - 1];
      }
      if (needle[index] === needle[matched]) {
        matched += 1;
      }
      fallback[index] = matched;
    }
    matched = 0;
    for (let index = 0; index < haystack.length; index++) {
      while (matched > 0 && haystack[index] !== needle[matched]) {
        matched = fallback[matched - 1];
      }
      if (haystack[index] === needle[matched]) {
        matched += 1;
        if (matched === needle.length) {
          return index - matched + 1;
        }
      }
    }
    return -1;
  }
}
