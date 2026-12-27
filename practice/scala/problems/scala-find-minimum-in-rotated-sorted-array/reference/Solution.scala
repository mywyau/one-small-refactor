class Solution {
  def findMin(nums: Array[Int]): Int = {
    var low: Int = 0
    var high: Int = nums.length - 1
    while (low < high) {
      val mid: Int = low + (high - low) / 2
      if (nums(mid) > nums(high)) {
        low = mid + 1
      } else {
        high = mid
      }
    }
    return nums(low)
  }
}
