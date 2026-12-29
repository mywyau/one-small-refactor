class Solution {
  def maxProfit(prices: Array[Int]): Int = {
    var profit: Int = 0
    locally {
      var day = 1
      while (day < prices.length) {
        profit += math.max(0, prices(day) - prices(day - 1))
        day += 1
      }
    }
    return profit
  }
}
