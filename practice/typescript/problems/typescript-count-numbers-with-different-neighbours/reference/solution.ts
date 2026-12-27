export class Solution {
  countDistinctNeighbours(limit: number): number {
    const digits: string = String(limit);
    const memo: number[][] = Array.from({ length: digits.length }, () => new Array<number>(11).fill(0));
    for (let index = 0; index < digits.length; index++) {
      for (let previous = 0; previous < 11; previous++) {
        memo[index][previous] = -1;
      }
    }
    return this.countWays(digits, 0, 10, true, memo);
  }

  private countWays(digits: string, index: number, previous: number, tight: boolean, memo: number[][]): number {
    if (index === digits.length) {
      if (previous === 10) {
        return 0;
      }
      return 1;
    }
    if (!tight && memo[index][previous] !== -1) {
      return memo[index][previous];
    }
    const limitDigit: number = digits[index].charCodeAt(0) - "0".charCodeAt(0);
    let top: number = 9;
    if (tight) {
      top = limitDigit;
    }
    let result: number = 0;
    for (let digit = 0; digit < top + 1; digit++) {
      if (digit !== previous) {
        let nextPrevious: number = digit;
        if (previous === 10 && digit === 0) {
          nextPrevious = 10;
        }
        result += this.countWays(digits, index + 1, nextPrevious, tight && digit === limitDigit, memo);
      }
    }
    if (!tight) {
      memo[index][previous] = result;
    }
    return result;
  }
}
