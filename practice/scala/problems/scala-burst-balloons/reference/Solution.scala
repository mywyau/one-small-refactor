class Solution {
  def maxCoins(nums: Array[Int]): Int = {
    val balloons: Array[Int] = Array.ofDim[Int](nums.length + 2)
    balloons(0) = 1
    balloons(balloons.length - 1) = 1
    locally {
      var i = 0
      while (i < nums.length) {
        balloons(i + 1) = nums(i)
        i += 1
      }
    }
    val best: Array[Array[Int]] = Array.ofDim[Int](balloons.length, balloons.length)
    locally {
      var gap = 2
      while (gap < balloons.length) {
        locally {
          var left = 0
          while (left < balloons.length - gap) {
            val right: Int = left + gap
            locally {
              var last = left + 1
              while (last < right) {
                val coins: Int = balloons(left) * balloons(last) * balloons(right)
                val total: Int = best(left)(last) + coins + best(last)(right)
                best(left)(right) = math.max(best(left)(right), total)
                last += 1
              }
            }
            left += 1
          }
        }
        gap += 1
      }
    }
    return best(0)(balloons.length - 1)
  }
}
