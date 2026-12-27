class Solution {
  def maxArea(height: Array[Int]): Int = {
    var left: Int = 0
    var right: Int = height.length - 1
    var best: Int = 0
    while (left < right) {
      val area: Int = (right - left) * math.min(height(left), height(right))
      best = math.max(best, area)
      if (height(left) <= height(right)) {
        left += 1
      } else {
        right -= 1
      }
    }
    return best
  }
}
