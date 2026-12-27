export class Solution {
  subsetsWithDup(nums: number[]): number[][] {
    const sortedValues: number[] = nums.slice();
    sortedValues.sort((a, b) => a - b);
    return this.search(sortedValues, 0, [], []);
  }

  private search(nums: number[], first: number, pathInput: number[], resultInput: number[][]): number[][] {
    const path: number[] = pathInput;
    let result: number[][] = resultInput;
    result.push(path.slice());
    for (let index = first; index < nums.length; index++) {
      if (index === first || nums[index] !== nums[index - 1]) {
        path.push(nums[index]);
        result = this.search(nums, index + 1, path, result);
        path.pop();
      }
    }
    return result;
  }
}
