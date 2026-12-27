export class Solution {
  insert(intervals: number[][], newInterval: number[]): number[][] {
    const result: number[][] = Array.from({ length: intervals.length + 1 }, () => new Array<number>(0).fill(0));
    let read: number = 0;
    let count: number = 0;
    let start: number = newInterval[0];
    let end: number = newInterval[1];
    while (read < intervals.length && intervals[read][1] < start) {
      result[count] = intervals[read];
      read += 1;
      count += 1;
    }
    while (read < intervals.length && intervals[read][0] <= end) {
      start = Math.min(start, intervals[read][0]);
      end = Math.max(end, intervals[read][1]);
      read += 1;
    }
    result[count] = [start, end];
    count += 1;
    while (read < intervals.length) {
      result[count] = intervals[read];
      count += 1;
      read += 1;
    }
    return result.slice(0, count);
  }
}
