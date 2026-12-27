export class Solution {
  networkDelayTime(times: number[][], n: number, k: number): number {
    const distances: number[] = this.shortestPaths(n + 1, times, k);
    let delay: number = 0;
    for (let nodeIndex = 1; nodeIndex < n + 1; nodeIndex++) {
      if (distances[nodeIndex] < 0) {
        return -1;
      }
      delay = Math.max(delay, distances[nodeIndex]);
    }
    return (delay | 0);
  }

  private shortestPaths(locations: number, roads: number[][], start: number): number[] {
    const distances: number[] = new Array<number>(locations).fill(0);
    const firstEdge: number[] = new Array<number>(locations).fill(0);
    const nextEdge: number[] = new Array<number>(roads.length).fill(0);
    for (let location = 0; location < locations; location++) {
      distances[location] = -1;
      firstEdge[location] = -1;
    }
    for (let edge = 0; edge < roads.length; edge++) {
      const origin: number = roads[edge][0];
      nextEdge[edge] = firstEdge[origin];
      firstEdge[origin] = edge;
    }
    distances[start] = 0;
    const frontier: number[][] = Array.from({ length: roads.length + 1 }, () => new Array<number>(0).fill(0));
    this.heapPush(frontier, 0, [0, start]);
    let size: number = 1;
    while (size > 0) {
      const entry: number[] = this.heapPop(frontier, size);
      size -= 1;
      const distance: number = entry[0];
      const location: number = (entry[1] | 0);
      if (distance === distances[location]) {
        let edge: number = firstEdge[location];
        while (edge !== -1) {
          const destination: number = roads[edge][1];
          const candidate: number = distance + roads[edge][2];
          if (distances[destination] < 0 || candidate < distances[destination]) {
            distances[destination] = candidate;
            this.heapPush(frontier, size, [candidate, destination]);
            size += 1;
          }
          edge = nextEdge[edge];
        }
      }
    }
    return distances;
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
