export class Solution {
  heapSort(nums: number[]): void {
    for (let root = Math.floor(nums.length / 2) - 1; root >= 0; root--) {
      this.siftDown(nums, root, nums.length);
    }
    for (let end = nums.length - 1; end > 0; end--) {
      this.swap(nums, 0, end);
      this.siftDown(nums, 0, end);
    }
  }

  private siftDown(nums: number[], root: number, size: number): void {
    while (root < Math.floor(size / 2)) {
      let child = root * 2 + 1;
      if (child + 1 < size && nums[child + 1] > nums[child]) child++;
      if (nums[root] >= nums[child]) return;
      this.swap(nums, root, child);
      root = child;
    }
  }

  private swap(nums: number[], left: number, right: number): void {
    const value = nums[left];
    nums[left] = nums[right];
    nums[right] = value;
  }
}
