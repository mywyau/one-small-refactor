export class Solution {
  convert(s: string, numRows: number): string {
    if (numRows === 1 || numRows >= s.length) {
      return s;
    }
    const output: string[] = new Array<string>(s.length).fill('\0');
    let written: number = 0;
    const period: number = 2 * (numRows - 1);
    for (let row = 0; row < numRows; row++) {
      let index: number = row;
      while (index < s.length) {
        output[written] = s[index];
        written += 1;
        const diagonal: number = index + period - 2 * row;
        if (row > 0 && row < numRows - 1 && diagonal < s.length) {
          output[written] = s[diagonal];
          written += 1;
        }
        index += period;
      }
    }
    return output.slice(0).join("");
  }
}
