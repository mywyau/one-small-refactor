class Solution {
  def largestRectangleArea(heights: Array[Int]): Int = {
    val stack: Array[Int] = Array.ofDim[Int](heights.length)
    var size: Int = 0
    var best: Int = 0
    locally {
      var right = 0
      while (right < heights.length + 1) {
        var current: Int = 0
        if (right < heights.length) {
          current = heights(right)
        }
        while (size > 0 && heights(stack(size - 1)) > current) {
          size -= 1
          val height: Int = heights(stack(size))
          var left: Int = -1
          if (size > 0) {
            left = stack(size - 1)
          }
          best = math.max(best, height * (right - left - 1))
        }
        if (right < heights.length) {
          stack(size) = right
          size += 1
        }
        right += 1
      }
    }
    return best
  }
}
