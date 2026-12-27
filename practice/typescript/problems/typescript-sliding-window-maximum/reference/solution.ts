export class Solution {
  maxSlidingWindow(nums: number[], k: number): number[] {
    if (k <= 0 || k > nums.length) {
      return [];
    }
    const result: number[] = new Array<number>(nums.length - k + 1).fill(0);
    const deque: number[] = new Array<number>(nums.length).fill(0);
    let front: number = 0;
    let back: number = 0;
    for (let index = 0; index < nums.length; index++) {
      if (front < back && deque[front] <= index - k) {
        front += 1;
      }
      while (front < back && nums[deque[back - 1]] <= nums[index]) {
        back -= 1;
      }
      deque[back] = index;
      back += 1;
      if (index + 1 >= k) {
        result[index - k + 1] = nums[deque[front]];
      }
    }
    return result;
  }
}
