export class Solution {
  scheduleTasks(tasks: number, prerequisites: number[][]): number[] {
    const incoming: number[] = new Array<number>(tasks).fill(0);
    const outgoing: number[] = new Array<number>(tasks).fill(0);
    for (const pair of prerequisites) {
      incoming[pair[0]] += 1;
      outgoing[pair[1]] += 1;
    }
    const dependents: number[][] = Array.from({ length: tasks }, () => new Array<number>(0).fill(0));
    for (let task = 0; task < tasks; task++) {
      dependents[task] = new Array<number>(outgoing[task]).fill(0);
      outgoing[task] = 0;
    }
    for (const pair of prerequisites) {
      const prerequisite: number = pair[1];
      dependents[prerequisite][outgoing[prerequisite]] = pair[0];
      outgoing[prerequisite] += 1;
    }
    const ready: number[][] = Array.from({ length: tasks }, () => new Array<number>(0).fill(0));
    let size: number = 0;
    for (let task = 0; task < tasks; task++) {
      if (incoming[task] === 0) {
        this.heapPush(ready, size, [task]);
        size += 1;
      }
    }
    const order: number[] = new Array<number>(tasks).fill(0);
    let count: number = 0;
    while (size > 0) {
      const task: number = this.heapPop(ready, size)[0];
      size -= 1;
      order[count] = task;
      count += 1;
      for (const dependent of dependents[task]) {
        incoming[dependent] -= 1;
        if (incoming[dependent] === 0) {
          this.heapPush(ready, size, [dependent]);
          size += 1;
        }
      }
    }
    if (count !== tasks) {
      return [];
    }
    return order;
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
