export class Solution {
  maxProfit(k: number, prices: number[]): number {
    if (k === 0 || prices.length < 2) {
      return 0;
    }
    if (k >= Math.trunc(prices.length / 2)) {
      let profit: number = 0;
      for (let day = 1; day < prices.length; day++) {
        profit += Math.max(0, prices[day] - prices[day - 1]);
      }
      return profit;
    }
    const buy: number[] = new Array<number>(k + 1).fill(0);
    const sell: number[] = new Array<number>(k + 1).fill(0);
    for (let transaction = 1; transaction < k + 1; transaction++) {
      buy[transaction] = -prices[0];
    }
    for (const price of prices) {
      for (let transaction = 1; transaction < k + 1; transaction++) {
        buy[transaction] = Math.max(buy[transaction], sell[transaction - 1] - price);
        sell[transaction] = Math.max(sell[transaction], buy[transaction] + price);
      }
    }
    return sell[k];
  }
}
