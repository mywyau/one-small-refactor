export class Solution {
  findMinArrowShots(points: number[][]): number {
    if (points.length === 0) {
      return 0;
    }
    const intervals: number[][] = points.slice();
    intervals.sort((left, right) => left[1] - right[1]);
    let arrows: number = 1;
    let position: number = intervals[0][1];
    for (let index = 1; index < intervals.length; index++) {
      if (intervals[index][0] > position) {
        position = intervals[index][1];
        arrows += 1;
      }
    }
    return arrows;
  }
}
