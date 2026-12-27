export class Solution {
  countdown(start: number, step: number): number[] {
    const values: number[] = [];
    let current = start;
    while (current >= 0) {
      values.push(current);
      current -= step;
    }
    return values;
  }
}
