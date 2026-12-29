export class Solution {
  maxProfit(prices: number[]): number {
    let firstBuy: number = -prices[0];
    let firstSell: number = 0;
    let secondBuy: number = firstBuy;
    let secondSell: number = 0;
    for (const price of prices) {
      firstBuy = Math.max(firstBuy, -price);
      firstSell = Math.max(firstSell, firstBuy + price);
      secondBuy = Math.max(secondBuy, firstSell - price);
      secondSell = Math.max(secondSell, secondBuy + price);
    }
    return secondSell;
  }
}
