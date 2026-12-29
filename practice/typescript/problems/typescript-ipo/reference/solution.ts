export class Solution {
  findMaximizedCapital(k: number, w: number, profits: number[], capital: number[]): number {
    const projects: number[][] = Array.from({ length: profits.length }, () => new Array<number>(2).fill(0));
    for (let index = 0; index < profits.length; index++) {
      projects[index][0] = capital[index];
      projects[index][1] = profits[index];
    }
    projects.sort((left, right) => left[0] - right[0]);
    const available: number[][] = Array.from({ length: profits.length }, () => new Array<number>(0).fill(0));
    let size: number = 0;
    let next: number = 0;
    let balance: number = w;
    for (let step = 0; step < k; step++) {
      while (next < projects.length && projects[next][0] <= balance) {
        this.heapPush(available, size, [-projects[next][1]]);
        size += 1;
        next += 1;
      }
      if (size === 0) {
        return balance;
      }
      const choice: number[] = this.heapPop(available, size);
      balance -= choice[0];
      size -= 1;
    }
    return balance;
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
