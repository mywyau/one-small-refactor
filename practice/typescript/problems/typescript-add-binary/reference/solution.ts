export class Solution {
  addBinary(a: string, b: string): string {
    const result: string[] = new Array<string>(Math.max(a.length, b.length) + 1).fill('\0');
    let write: number = result.length;
    let i: number = a.length - 1;
    let j: number = b.length - 1;
    let carry: number = 0;
    while (i >= 0 || j >= 0 || carry > 0) {
      let total: number = carry;
      if (i >= 0) {
        total += a[i].charCodeAt(0) - "0".charCodeAt(0);
        i -= 1;
      }
      if (j >= 0) {
        total += b[j].charCodeAt(0) - "0".charCodeAt(0);
        j -= 1;
      }
      write -= 1;
      result[write] = String.fromCharCode("0".charCodeAt(0) + total % 2);
      carry = Math.trunc(total / 2);
    }
    return result.slice(write).join("");
  }
}
