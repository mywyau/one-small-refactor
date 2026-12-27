export class Solution {
  evalRpn(tokens: string[]): number {
    const stack: number[] = new Array<number>(tokens.length).fill(0);
    let size: number = 0;
    for (const token of tokens) {
      if (token === "+" || token === "-" || token === "*" || token === "/") {
        const right: number = stack[size - 1];
        const left: number = stack[size - 2];
        size -= 1;
        if (token === "+") {
          stack[size - 1] = left + right;
        } else if (token === "-") {
          stack[size - 1] = left - right;
        } else if (token === "*") {
          stack[size - 1] = left * right;
        } else {
          stack[size - 1] = Math.trunc(left / right);
        }
      } else {
        const number = Number(token);
        stack[size] = number;
        size += 1;
      }
    }
    return stack[0];
  }
}
