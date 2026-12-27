export class Solution {
  eraseOverlapIntervals(intervals: number[][]): number {
    if (intervals.length === 0) {
      return 0;
    }
    const ordered: number[][] = intervals.slice();
    ordered.sort((left, right) => left[1] - right[1]);
    let end: number = ordered[0][1];
    let removed: number = 0;
    for (let index = 1; index < ordered.length; index++) {
      if (ordered[index][0] < end) {
        removed += 1;
      } else {
        end = ordered[index][1];
      }
    }
    return removed;
  }
}
