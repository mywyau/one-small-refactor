class Solution {
  def minSubArrayLen(target: Int, nums: Array[Int]): Int = {
    var best: Int = nums.length + 1
    var left: Int = 0
    var total: Int = 0
    locally {
      var right = 0
      while (right < nums.length) {
        total += nums(right)
        while (total >= target) {
          best = math.min(best, right - left + 1)
          total -= nums(left)
          left += 1
        }
        right += 1
      }
    }
    if (best > nums.length) {
      return 0
    }
    return best
  }
}
