export class Solution {
  multiply(num1: string, num2: string): string {
    const digits: number[] = new Array<number>(num1.length + num2.length).fill(0);
    const zero: number = "0".charCodeAt(0);
    for (let i = num1.length - 1; i > -1; i--) {
      for (let j = num2.length - 1; j > -1; j--) {
        const product: number = (num1[i].charCodeAt(0) - zero) * (num2[j].charCodeAt(0) - zero);
        const index: number = i + j + 1;
        const total: number = digits[index] + product;
        digits[index] = total % 10;
        digits[index - 1] += Math.trunc(total / 10);
      }
    }
    let start: number = 0;
    while (start + 1 < digits.length && digits[start] === 0) {
      start += 1;
    }
    const output: string[] = new Array<string>(digits.length - start).fill('\0');
    for (let i = start; i < digits.length; i++) {
      output[i - start] = String.fromCharCode(digits[i] + zero);
    }
    return output.slice(0).join("");
  }
}
