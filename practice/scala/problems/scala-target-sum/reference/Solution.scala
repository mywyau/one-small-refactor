class Solution {
  def findTargetSumWays(nums: Array[Int], target: Int): Int = {
    var total: Int = 0
    for (value <- nums) {
      total += value
    }
    if (target < -total || target > total || (total + target) % 2 != 0) {
      return 0
    }
    val positiveSum: Int = (total + target) / 2
    val ways: Array[Int] = Array.ofDim[Int](positiveSum + 1)
    ways(0) = 1
    for (value <- nums) {
      locally {
        var subtotal = positiveSum
        while (subtotal > value - 1) {
          ways(subtotal) += ways(subtotal - value)
          subtotal -= 1
        }
      }
    }
    return ways(positiveSum)
  }
}
