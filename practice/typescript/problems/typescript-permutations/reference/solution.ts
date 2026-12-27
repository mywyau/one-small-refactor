export class Solution {
  permute(nums: number[]): number[][] {
    const used: boolean[] = new Array<boolean>(nums.length).fill(false);
    return this.search(nums, used, [], []);
  }

  private search(nums: number[], used: boolean[], pathInput: number[], resultInput: number[][]): number[][] {
    const path: number[] = pathInput;
    let result: number[][] = resultInput;
    if (path.length === nums.length) {
      result.push(path.slice());
      return result;
    }
    for (let index = 0; index < nums.length; index++) {
      if (!used[index]) {
        used[index] = true;
        path.push(nums[index]);
        result = this.search(nums, used, path, result);
        path.pop();
        used[index] = false;
      }
    }
    return result;
  }
}
