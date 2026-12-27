export class Solution {
  minEatingSpeed(piles: number[], h: number): number {
    let low: number = 1;
    let high: number = 1;
    for (const pile of piles) {
      high = Math.max(high, pile);
    }
    while (low < high) {
      const speed: number = low + Math.trunc((high - low) / 2);
      let hours: number = 0;
      for (const pile of piles) {
        hours += Math.trunc((pile - 1) / speed) + 1;
      }
      if (hours > h) {
        low = speed + 1;
      } else {
        high = speed;
      }
    }
    return low;
  }
}
