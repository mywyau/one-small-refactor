export class Solution {
  combinationSum2(candidates: number[], target: number): number[][] {
    const sortedValues: number[] = candidates.slice();
    sortedValues.sort((a, b) => a - b);
    return this.search(sortedValues, 0, target, [], []);
  }

  private search(values: number[], first: number, remaining: number, pathInput: number[], resultInput: number[][]): number[][] {
    const path: number[] = pathInput;
    let result: number[][] = resultInput;
    if (remaining === 0) {
      result.push(path.slice());
      return result;
    }
    let index: number = first;
    while (index < values.length && values[index] <= remaining) {
      if (index === first || values[index] !== values[index - 1]) {
        path.push(values[index]);
        result = this.search(values, index + 1, remaining - values[index], path, result);
        path.pop();
      }
      index += 1;
    }
    return result;
  }
}
