class Solution {
  def findPeakElement(nums: Array[Int]): Int = {
    var left: Int = 0
    var right: Int = nums.length - 1
    while (left < right) {
      val middle: Int = left + (right - left) / 2
      if (nums(middle) < nums(middle + 1)) {
        left = middle + 1
      } else {
        right = middle
      }
    }
    return left
  }
}
