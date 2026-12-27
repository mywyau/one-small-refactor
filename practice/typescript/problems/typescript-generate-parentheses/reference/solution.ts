export class Solution {
  generateParenthesis(n: number): string[] {
    return this.build("", n, n, []);
  }

  private build(prefixValue: string, opens: number, closes: number, resultInput: string[]): string[] {
    let result: string[] = resultInput;
    if (opens === 0 && closes === 0) {
      result.push(prefixValue);
      return result;
    }
    if (opens > 0) {
      result = this.build(prefixValue + "(", opens - 1, closes, result);
    }
    if (closes > opens) {
      result = this.build(prefixValue + ")", opens, closes - 1, result);
    }
    return result;
  }
}
