export class Solution {
  partition(s: string): string[][] {
    return this.search(s, 0, [], []);
  }

  private search(s: string, start: number, pathInput: string[], resultInput: string[][]): string[][] {
    const path: string[] = pathInput;
    let result: string[][] = resultInput;
    if (start === s.length) {
      result.push(path.slice());
      return result;
    }
    for (let end = start; end < s.length; end++) {
      if (this.palindrome(s, start, end)) {
        path.push(s.slice(start, end + 1));
        result = this.search(s, end + 1, path, result);
        path.pop();
      }
    }
    return result;
  }

  private palindrome(s: string, start: number, end: number): boolean {
    let left: number = start;
    let right: number = end;
    while (left < right) {
      if (s[left] !== s[right]) {
        return false;
      }
      left += 1;
      right -= 1;
    }
    return true;
  }
}
