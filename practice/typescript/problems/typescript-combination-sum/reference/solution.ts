export class Solution {
  combinationSum(candidates: number[], target: number): number[][] {
    return this.search(candidates, 0, target, [], []);
  }

  private search(candidates: number[], first: number, remaining: number, pathInput: number[], resultInput: number[][]): number[][] {
    const path: number[] = pathInput;
    let result: number[][] = resultInput;
    if (remaining === 0) {
      result.push(path.slice());
      return result;
    }
    for (let index = first; index < candidates.length; index++) {
      const value: number = candidates[index];
      if (value <= remaining) {
        path.push(value);
        result = this.search(candidates, index, remaining - value, path, result);
        path.pop();
      }
    }
    return result;
  }
}
