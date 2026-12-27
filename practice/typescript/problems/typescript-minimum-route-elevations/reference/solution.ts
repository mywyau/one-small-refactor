export class Solution {
  rangeMinimums(elevations: number[], ranges: number[][]): number[] {
    const size: number = elevations.length;
    if (size === 0) {
      return [];
    }
    const logs: number[] = new Array<number>(size + 1).fill(0);
    for (let length = 2; length < logs.length; length++) {
      logs[length] = 1 + logs[Math.trunc(length / 2)];
    }
    const table: number[][] = Array.from({ length: logs[size] + 1 }, () => new Array<number>(size).fill(0));
    table[0] = elevations.slice();
    for (let level = 1; level < table.length; level++) {
      const half: number = 1 << level - 1;
      for (let index = 0; index < size - 2 * half + 1; index++) {
        table[level][index] = Math.min(table[level - 1][index], table[level - 1][index + half]);
      }
    }
    const result: number[] = new Array<number>(ranges.length).fill(0);
    for (let index = 0; index < ranges.length; index++) {
      const left: number = ranges[index][0];
      const right: number = ranges[index][1];
      const level: number = logs[right - left + 1];
      result[index] = Math.min(table[level][left], table[level][right - (1 << level) + 1]);
    }
    return result;
  }
}
