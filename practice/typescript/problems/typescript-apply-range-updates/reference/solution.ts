export class Solution {
  applyUpdates(size: number, updates: number[][]): number[] {
    const difference: number[] = new Array<number>(size).fill(0);
    for (const update of updates) {
      const first: number = update[0];
      const last: number = update[1];
      const change: number = update[2];
      difference[first] += change;
      if (last + 1 < size) {
        difference[last + 1] -= change;
      }
    }
    for (let index = 1; index < size; index++) {
      difference[index] += difference[index - 1];
    }
    return difference;
  }
}
