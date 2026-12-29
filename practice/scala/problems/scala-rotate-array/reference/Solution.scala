class Solution {
  def rotate(nums: Array[Int], k: Int): Unit = {
    if (nums.length == 0) {
      return
    }
    val shift: Int = k % nums.length
    reverseRange(nums, 0, nums.length - 1)
    reverseRange(nums, 0, shift - 1)
    reverseRange(nums, shift, nums.length - 1)
  }

  private def reverseRange(nums: Array[Int], start: Int, end: Int): Unit = {
    var left: Int = start
    var right: Int = end
    while (left < right) {
      val value: Int = nums(left)
      nums(left) = nums(right)
      nums(right) = value
      left += 1
      right -= 1
    }
  }
}
