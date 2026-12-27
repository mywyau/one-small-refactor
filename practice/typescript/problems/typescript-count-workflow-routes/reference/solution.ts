export class Solution {
  countRoutes(tasks: number, links: number[][], start: number, finish: number): number {
    const incoming: number[] = new Array<number>(tasks).fill(0);
    const degree: number[] = new Array<number>(tasks).fill(0);
    for (const link of links) {
      degree[link[0]] += 1;
      incoming[link[1]] += 1;
    }
    const nextTasks: number[][] = Array.from({ length: tasks }, () => new Array<number>(0).fill(0));
    for (let task = 0; task < tasks; task++) {
      nextTasks[task] = new Array<number>(degree[task]).fill(0);
      degree[task] = 0;
    }
    for (const link of links) {
      const origin: number = link[0];
      nextTasks[origin][degree[origin]] = link[1];
      degree[origin] += 1;
    }
    const paths: number[] = new Array<number>(tasks).fill(0);
    paths[start] = 1;
    const queue: number[] = new Array<number>(tasks).fill(0);
    let next: number = 0;
    for (let task = 0; task < tasks; task++) {
      if (incoming[task] === 0) {
        queue[next] = task;
        next += 1;
      }
    }
    let read: number = 0;
    while (read < next) {
      const task: number = queue[read];
      read += 1;
      for (const neighbor of nextTasks[task]) {
        paths[neighbor] = (paths[neighbor] + paths[task]) % 1000000007;
        incoming[neighbor] -= 1;
        if (incoming[neighbor] === 0) {
          queue[next] = neighbor;
          next += 1;
        }
      }
    }
    return paths[finish];
  }
}
