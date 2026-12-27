export class Solution {
  letterCombinations(digits: string): string[] {
    const result: string[] = [];
    if (digits.length === 0) {
      return result;
    }
    const letters: string[] = ["abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"];
    return this.expand(digits, letters, 0, "", result);
  }

  private expand(digits: string, letters: string[], index: number, prefixValue: string, resultInput: string[]): string[] {
    let result: string[] = resultInput;
    if (index === digits.length) {
      result.push(prefixValue);
      return result;
    }
    const choices: string = letters[digits[index].charCodeAt(0) - "2".charCodeAt(0)];
    for (let choice = 0; choice < choices.length; choice++) {
      result = this.expand(digits, letters, index + 1, prefixValue + choices.slice(choice, choice + 1), result);
    }
    return result;
  }
}
