export class Solution {
  romanToInt(s: string): number {
    let total: number = 0;
    let nextValue: number = 0;
    for (let index = s.length - 1; index > -1; index--) {
      const value: number = this.romanValue(s[index]);
      if (value < nextValue) {
        total -= value;
      } else {
        total += value;
      }
      nextValue = value;
    }
    return total;
  }

  private romanValue(symbol: string): number {
    if (symbol === "I") {
      return 1;
    }
    if (symbol === "V") {
      return 5;
    }
    if (symbol === "X") {
      return 10;
    }
    if (symbol === "L") {
      return 50;
    }
    if (symbol === "C") {
      return 100;
    }
    if (symbol === "D") {
      return 500;
    }
    return 1000;
  }
}
