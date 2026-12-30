export class Solution {
  quickSort(nums: number[]): void {
    this.sortRange(nums, 0, nums.length - 1);
  }

  private sortRange(nums: number[], low: number, high: number): void {
    while (low < high) {
      const pivot = nums[low + Math.floor((high - low) / 2)];
      let less = low;
      let index = low;
      let greater = high;

      while (index <= greater) {
        if (nums[index] < pivot) {
          this.swap(nums, less, index);
          less++;
          index++;
        } else if (nums[index] > pivot) {
          this.swap(nums, index, greater);
          greater--;
        } else {
          index++;
        }
      }

      // Recurse into the smaller side to keep the call stack shallow.
      if (less - low < high - greater) {
        this.sortRange(nums, low, less - 1);
        low = greater + 1;
      } else {
        this.sortRange(nums, greater + 1, high);
        high = less - 1;
      }
    }
  }

  private swap(nums: number[], left: number, right: number): void {
    const value = nums[left];
    nums[left] = nums[right];
    nums[right] = value;
  }
}
