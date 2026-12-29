export class Solution {
  calculate(s: string): number {
    const totals: number[] = new Array<number>(s.length).fill(0);
    const signs: number[] = new Array<number>(s.length).fill(0);
    let depth: number = 0;
    let total: number = 0;
    let sign: number = 1;
    let index: number = 0;
    while (index < s.length) {
      const token: string = s[index];
      if ((token >= "0" && token <= "9")) {
        let number: number = 0;
        while (index < s.length && (s[index] >= "0" && s[index] <= "9")) {
          number = number * 10 + s[index].charCodeAt(0) - "0".charCodeAt(0);
          index += 1;
        }
        total += sign * number;
      } else {
        if (token === "+") {
          sign = 1;
        } else if (token === "-") {
          sign = -1;
        } else if (token === "(") {
          totals[depth] = total;
          signs[depth] = sign;
          depth += 1;
          total = 0;
          sign = 1;
        } else if (token === ")") {
          depth -= 1;
          total = totals[depth] + signs[depth] * total;
        }
        index += 1;
      }
    }
    return total;
  }
}
