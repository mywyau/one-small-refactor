class Solution {
  def searchRange(nums: Array[Int], target: Int): Array[Int] = {
    val first: Int = boundary(nums, target, false)
    if (first == nums.length || nums(first) != target) {
      return Array(-1, -1)
    }
    return Array(first, boundary(nums, target, true) - 1)
  }

  private def boundary(nums: Array[Int], target: Int, afterEqual: Boolean): Int = {
    var left: Int = 0
    var right: Int = nums.length
    while (left < right) {
      val middle: Int = left + (right - left) / 2
      if (nums(middle) < target || afterEqual && nums(middle) == target) {
        left = middle + 1
      } else {
        right = middle
      }
    }
    return left
  }
}
