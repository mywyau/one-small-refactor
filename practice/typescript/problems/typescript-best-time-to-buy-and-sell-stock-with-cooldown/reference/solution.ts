export class Solution {
  maxProfit(prices: number[]): number {
    if (prices.length === 0) {
      return 0;
    }
    let holding: number = -prices[0];
    let sold: number = 0;
    let resting: number = 0;
    for (let day = 1; day < prices.length; day++) {
      const buyOrHold: number = Math.max(holding, resting - prices[day]);
      const nextRest: number = Math.max(resting, sold);
      sold = holding + prices[day];
      holding = buyOrHold;
      resting = nextRest;
    }
    return Math.max(sold, resting);
  }
}
