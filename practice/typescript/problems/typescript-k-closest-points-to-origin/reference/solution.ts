export class Solution {
  kClosest(points: number[][], k: number): number[][] {
    if (k === 0) {
      return [];
    }
    const heap: number[][] = Array.from({ length: k }, () => new Array<number>(0).fill(0));
    let size: number = 0;
    for (let index = 0; index < points.length; index++) {
      const x: number = points[index][0];
      const y: number = points[index][1];
      const distance: number = x * x + y * y;
      if (size < k) {
        this.heapPush(heap, size, [-distance, index]);
        size += 1;
      } else if (-distance > heap[0][0]) {
        this.heapPop(heap, size);
        this.heapPush(heap, size - 1, [-distance, index]);
      }
    }
    const nearest: number[][] = Array.from({ length: k }, () => new Array<number>(0).fill(0));
    for (let index = 0; index < k; index++) {
      nearest[index] = points[(heap[index][1] | 0)];
    }
    return nearest;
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
