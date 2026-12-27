export class Solution {
  change(amount: number, coins: number[]): number {
    const combinations: number[] = new Array<number>(amount + 1).fill(0);
    combinations[0] = 1;
    for (const coin of coins) {
      for (let subtotal = coin; subtotal < amount + 1; subtotal++) {
        combinations[subtotal] += combinations[subtotal - coin];
      }
    }
    return combinations[amount];
  }
}
