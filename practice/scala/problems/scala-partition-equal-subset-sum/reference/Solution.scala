class Solution {
  def canPartition(nums: Array[Int]): Boolean = {
    var total: Int = 0
    for (value <- nums) {
      total += value
    }
    if (total % 2 != 0) {
      return false
    }
    val target: Int = total / 2
    val reachable: Array[Boolean] = Array.ofDim[Boolean](target + 1)
    reachable(0) = true
    for (value <- nums) {
      locally {
        var sumValue = target
        while (sumValue > value - 1) {
          reachable(sumValue) = reachable(sumValue) || reachable(sumValue - value)
          sumValue -= 1
        }
      }
    }
    return reachable(target)
  }
}
