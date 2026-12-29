class Solution {
  def mySqrt(x: Int): Int = {
    var left: Int = 1
    var right: Int = x
    while (left <= right) {
      val middle: Int = left + (right - left) / 2
      if (middle <= x / middle) {
        left = middle + 1
      } else {
        right = middle - 1
      }
    }
    return right
  }
}
