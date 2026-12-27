export class Solution {
  lengthOfLis(nums: number[]): number {
    const smallestTails: number[] = new Array<number>(nums.length).fill(0);
    let length: number = 0;
    for (const value of nums) {
      let left: number = 0;
      let right: number = length;
      while (left < right) {
        const mid: number = left + Math.trunc((right - left) / 2);
        if (smallestTails[mid] < value) {
          left = mid + 1;
        } else {
          right = mid;
        }
      }
      smallestTails[left] = value;
      if (left === length) {
        length += 1;
      }
    }
    return length;
  }
}
