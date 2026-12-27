export class Solution {
  minimumAssignmentCost(costs: number[][]): number {
    const size: number = costs.length;
    const count: number = 1 << size;
    const minimum: number[] = new Array<number>(count).fill(0);
    for (let mask = 1; mask < count; mask++) {
      minimum[mask] = 2147483647;
    }
    for (let mask = 0; mask < count - 1; mask++) {
      let worker: number = 0;
      let bits: number = mask;
      while (bits > 0) {
        bits &= bits - 1;
        worker += 1;
      }
      for (let shift = 0; shift < size; shift++) {
        const bit: number = 1 << shift;
        if ((mask & bit) === 0) {
          const next: number = mask | bit;
          minimum[next] = Math.min(minimum[next], minimum[mask] + costs[worker][shift]);
        }
      }
    }
    return minimum[count - 1];
  }
}
