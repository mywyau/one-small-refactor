export class Solution {
  isNStraightHand(hand: number[], groupSize: number): boolean {
    if (groupSize <= 0 || hand.length % groupSize !== 0) {
      return false;
    }
    const values: number[] = hand.slice();
    values.sort((a, b) => a - b);
    const frequency: Map<number, number> = new Map<number, number>();
    for (const value of values) {
      frequency.set(value, (frequency.get(value) ?? 0) + 1);
    }
    for (const first of values) {
      if ((frequency.get(first) ?? 0) > 0) {
        for (let offset = 0; offset < groupSize; offset++) {
          const value: number = first + offset;
          const available: number = (frequency.get(value) ?? 0);
          if (available === 0) {
            return false;
          }
          frequency.set(value, available - 1);
        }
      }
    }
    return true;
  }
}
