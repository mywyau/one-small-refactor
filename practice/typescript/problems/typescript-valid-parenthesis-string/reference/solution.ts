export class Solution {
  checkValidString(s: string): boolean {
    let minimum: number = 0;
    let maximum: number = 0;
    for (let i = 0; i < s.length; i++) {
      const token: string = s[i];
      if (token === "(") {
        minimum += 1;
        maximum += 1;
      } else if (token === ")") {
        minimum -= 1;
        maximum -= 1;
      } else {
        minimum -= 1;
        maximum += 1;
      }
      if (maximum < 0) {
        return false;
      }
      minimum = Math.max(0, minimum);
    }
    return minimum === 0;
  }
}
