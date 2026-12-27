export class Solution {
  countMatchingWeights(north: number[], south: number[], east: number[], west: number[], target: number): number {
    const pairCounts: Map<number, number> = new Map<number, number>();
    for (const first of north) {
      for (const second of south) {
        const weight: number = first + second;
        pairCounts.set(weight, (pairCounts.get(weight) ?? 0) + 1);
      }
    }
    let result: number = 0;
    for (const first of east) {
      for (const second of west) {
        const needed: number = target - first - second;
        result += (pairCounts.get(needed) ?? 0);
      }
    }
    return result;
  }
}
