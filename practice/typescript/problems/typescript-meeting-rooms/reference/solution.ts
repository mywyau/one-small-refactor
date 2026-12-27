export class Solution {
  canAttendMeetings(intervals: number[][]): boolean {
    const ordered: number[][] = intervals.slice();
    ordered.sort((left, right) => left[0] - right[0]);
    for (let index = 1; index < ordered.length; index++) {
      if (ordered[index][0] < ordered[index - 1][1]) {
        return false;
      }
    }
    return true;
  }
}
