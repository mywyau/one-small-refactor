class Solution {
  def maxProfit(prices: Array[Int]): Int = {
    if (prices.length == 0) {
      return 0
    }
    var holding: Int = -prices(0)
    var sold: Int = 0
    var resting: Int = 0
    locally {
      var day = 1
      while (day < prices.length) {
        val buyOrHold: Int = math.max(holding, resting - prices(day))
        val nextRest: Int = math.max(resting, sold)
        sold = holding + prices(day)
        holding = buyOrHold
        resting = nextRest
        day += 1
      }
    }
    return math.max(sold, resting)
  }
}
