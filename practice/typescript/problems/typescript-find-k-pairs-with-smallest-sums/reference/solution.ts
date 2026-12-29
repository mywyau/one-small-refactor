export class Solution {
  kSmallestPairs(nums1: number[], nums2: number[], k: number): number[][] {
    const result: number[][] = [];
    if (nums2.length === 0 || k === 0) {
      return result;
    }
    const rows: number = Math.min(k, nums1.length);
    const heap: number[][] = Array.from({ length: rows }, () => new Array<number>(0).fill(0));
    let size: number = 0;
    for (let index = 0; index < rows; index++) {
      const sumValue: number = nums1[index] + nums2[0];
      this.heapPush(heap, size, [sumValue, index, 0]);
      size += 1;
    }
    while (size > 0 && result.length < k) {
      const entry: number[] = this.heapPop(heap, size);
      size -= 1;
      const row: number = (entry[1] | 0);
      const col: number = (entry[2] | 0);
      result.push([nums1[row], nums2[col]]);
      if (col + 1 < nums2.length) {
        const sumValue: number = nums1[row] + nums2[col + 1];
        this.heapPush(heap, size, [sumValue, row, col + 1]);
        size += 1;
      }
    }
    return result;
  }

  private heapPush(heap: number[][], size: number, entry: number[]): void {
    let index: number = size;
    while (index > 0) {
      const parent: number = Math.trunc((index - 1) / 2);
      if (heap[parent][0] <= entry[0]) {
        heap[index] = entry;
        return;
      }
      heap[index] = heap[parent];
      index = parent;
    }
    heap[0] = entry;
  }

  private heapPop(heap: number[][], size: number): number[] {
    const smallest: number[] = heap[0];
    const last: number[] = heap[size - 1];
    const remaining: number = size - 1;
    let index: number = 0;
    let child: number = 1;
    while (child < remaining) {
      if (child + 1 < remaining && heap[child + 1][0] < heap[child][0]) {
        child += 1;
      }
      if (last[0] <= heap[child][0]) {
        heap[index] = last;
        return smallest;
      }
      heap[index] = heap[child];
      index = child;
      child = 2 * index + 1;
    }
    heap[index] = last;
    return smallest;
  }
}
