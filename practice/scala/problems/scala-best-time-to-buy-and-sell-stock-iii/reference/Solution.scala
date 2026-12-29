class Solution {
  def maxProfit(prices: Array[Int]): Int = {
    var firstBuy: Int = -prices(0)
    var firstSell: Int = 0
    var secondBuy: Int = firstBuy
    var secondSell: Int = 0
    for (price <- prices) {
      firstBuy = math.max(firstBuy, -price)
      firstSell = math.max(firstSell, firstBuy + price)
      secondBuy = math.max(secondBuy, firstSell - price)
      secondSell = math.max(secondSell, secondBuy + price)
    }
    return secondSell
  }
}
