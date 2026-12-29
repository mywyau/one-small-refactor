class Solution {
  def searchInsert(nums: Array[Int], target: Int): Int = {
    var left: Int = 0
    var right: Int = nums.length
    while (left < right) {
      val middle: Int = left + (right - left) / 2
      if (nums(middle) < target) {
        left = middle + 1
      } else {
        right = middle
      }
    }
    return left
  }
}
