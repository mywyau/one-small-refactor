export class Solution {
  countCompatibleProfiles(profiles: number[], availableMasks: number[]): number[] {
    const counts: number[] = new Array<number>(1 << 16).fill(0);
    for (const profile of profiles) {
      counts[profile] += 1;
    }
    for (let bit = 0; bit < 16; bit++) {
      const flag: number = 1 << bit;
      for (let mask = 0; mask < counts.length; mask++) {
        if ((mask & flag) !== 0) {
          counts[mask] += counts[mask ^ flag];
        }
      }
    }
    const results: number[] = new Array<number>(availableMasks.length).fill(0);
    for (let index = 0; index < results.length; index++) {
      results[index] = counts[availableMasks[index]];
    }
    return results;
  }
}
