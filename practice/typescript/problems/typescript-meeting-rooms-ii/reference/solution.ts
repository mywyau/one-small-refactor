export class Solution {
  minMeetingRooms(intervals: number[][]): number {
    const starts: number[] = new Array<number>(intervals.length).fill(0);
    const ends: number[] = new Array<number>(intervals.length).fill(0);
    let count: number = 0;
    for (const interval of intervals) {
      if (interval[0] < interval[1]) {
        starts[count] = interval[0];
        ends[count] = interval[1];
        count += 1;
      }
    }
    const sortedStarts: number[] = starts.slice(0, count);
    const sortedEnds: number[] = ends.slice(0, count);
    sortedStarts.sort((a, b) => a - b);
    sortedEnds.sort((a, b) => a - b);
    let peak: number = 0;
    let active: number = 0;
    let ending: number = 0;
    for (const start of sortedStarts) {
      while (ending < count && sortedEnds[ending] <= start) {
        active -= 1;
        ending += 1;
      }
      active += 1;
      peak = Math.max(peak, active);
    }
    return peak;
  }
}
