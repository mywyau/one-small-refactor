export class Solution {
  lastStoneWeight(stones: number[]): number {
    const heap: number[][] = Array.from({ length: stones.length }, () => new Array<number>(0).fill(0));
    let size: number = 0;
    for (const stone of stones) {
      this.heapPush(heap, size, [-stone]);
      size += 1;
    }
    while (size > 1) {
      const largest: number = -this.heapPop(heap, size)[0];
      size -= 1;
      const next: number = -this.heapPop(heap, size)[0];
      size -= 1;
      if (largest > next) {
        this.heapPush(heap, size, [next - largest]);
        size += 1;
      }
    }
    if (size === 0) {
      return 0;
    }
    return -heap[0][0];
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
