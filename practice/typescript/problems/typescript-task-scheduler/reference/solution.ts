export class Solution {
  leastInterval(tasks: string[], n: number): number {
    const counts: number[] = new Array<number>(26).fill(0);
    for (const task of tasks) {
      counts[task.charCodeAt(0) - "A".charCodeAt(0)] += 1;
    }
    let mostFrequent: number = 0;
    let tied: number = 0;
    for (const count of counts) {
      if (count > mostFrequent) {
        mostFrequent = count;
        tied = 1;
      } else if (count === mostFrequent) {
        tied += 1;
      }
    }
    if (mostFrequent === 0) {
      return 0;
    }
    return Math.max(tasks.length, (mostFrequent - 1) * (n + 1) + tied);
  }
}
