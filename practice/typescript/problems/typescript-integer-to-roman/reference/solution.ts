export class Solution {
  intToRoman(num: number): string {
    const values: number[] = [1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1];
    const symbols: string[] = ["M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"];
    let remaining: number = num;
    let result: string = "";
    for (let index = 0; index < values.length; index++) {
      while (remaining >= values[index]) {
        result = result + symbols[index];
        remaining -= values[index];
      }
    }
    return result;
  }
}
