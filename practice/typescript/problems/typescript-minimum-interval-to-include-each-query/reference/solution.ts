export class Solution {
  minInterval(intervals: number[][], queries: number[]): number[] {
    const ordered: number[][] = intervals.slice();
    ordered.sort((left, right) => left[0] - right[0]);
    const indexed: number[][] = Array.from({ length: queries.length }, () => new Array<number>(2).fill(0));
    for (let index = 0; index < queries.length; index++) {
      indexed[index][0] = queries[index];
      indexed[index][1] = index;
    }
    indexed.sort((left, right) => left[0] - right[0]);
    const answers: number[] = new Array<number>(queries.length).fill(0);
    const heap: number[][] = Array.from({ length: ordered.length }, () => new Array<number>(0).fill(0));
    let size: number = 0;
    let current: number = 0;
    for (const query of indexed) {
      const value: number = query[0];
      while (current < ordered.length && ordered[current][0] <= value) {
        const end: number = ordered[current][1];
        const length: number = end - ordered[current][0] + 1;
        this.heapPush(heap, size, [length, end]);
        size += 1;
        current += 1;
      }
      while (size > 0 && heap[0][1] < value) {
        this.heapPop(heap, size);
        size -= 1;
      }
      if (size === 0) {
        answers[query[1]] = -1;
      } else {
        answers[query[1]] = heap[0][0];
      }
    }
    return answers;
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
