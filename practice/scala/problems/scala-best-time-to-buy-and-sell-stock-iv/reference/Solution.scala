class Solution {
  def maxProfit(k: Int, prices: Array[Int]): Int = {
    if (k == 0 || prices.length < 2) {
      return 0
    }
    if (k >= prices.length / 2) {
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
    val buy: Array[Int] = Array.ofDim[Int](k + 1)
    val sell: Array[Int] = Array.ofDim[Int](k + 1)
    locally {
      var transaction = 1
      while (transaction < k + 1) {
        buy(transaction) = -prices(0)
        transaction += 1
      }
    }
    for (price <- prices) {
      locally {
        var transaction = 1
        while (transaction < k + 1) {
          buy(transaction) = math.max(buy(transaction), sell(transaction - 1) - price)
          sell(transaction) = math.max(sell(transaction), buy(transaction) + price)
          transaction += 1
        }
      }
    }
    return sell(k)
  }
}
