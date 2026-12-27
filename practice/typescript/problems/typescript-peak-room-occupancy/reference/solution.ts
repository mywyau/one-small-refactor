export class Solution {
  peakOccupancy(visits: number[][]): number {
    const events: number[][] = Array.from({ length: visits.length * 2 }, () => new Array<number>(2).fill(0));
    let count: number = 0;
    for (const visit of visits) {
      if (visit[0] < visit[1]) {
        events[count][0] = visit[0];
        events[count][1] = 1;
        events[count + 1][0] = visit[1];
        events[count + 1][1] = -1;
        count += 2;
      }
    }
    const ordered: number[][] = events.slice(0, count);
    ordered.sort((left, right) => left[0] - right[0]);
    let current: number = 0;
    let peak: number = 0;
    let i: number = 0;
    while (i < count) {
      const time: number = ordered[i][0];
      while (i < count && ordered[i][0] === time) {
        current += ordered[i][1];
        i += 1;
      }
      peak = Math.max(peak, current);
    }
    return peak;
  }
}
