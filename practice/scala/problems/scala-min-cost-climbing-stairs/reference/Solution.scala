class Solution {
  def minCostClimbingStairs(cost: Array[Int]): Int = {
    var twoBack: Int = 0
    var oneBack: Int = 0
    for (price <- cost) {
      val current: Int = price + math.min(oneBack, twoBack)
      twoBack = oneBack
      oneBack = current
    }
    return math.min(oneBack, twoBack)
  }
}
