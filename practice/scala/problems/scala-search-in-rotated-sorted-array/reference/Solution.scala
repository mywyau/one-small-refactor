class Solution {
  def search(nums: Array[Int], target: Int): Int = {
    var low: Int = 0
    var high: Int = nums.length - 1
    while (low <= high) {
      val mid: Int = low + (high - low) / 2
      if (nums(mid) == target) {
        return mid
      }
      if (nums(low) <= nums(mid)) {
        if (nums(low) <= target && target < nums(mid)) {
          high = mid - 1
        } else {
          low = mid + 1
        }
      } else if (nums(mid) < target && target <= nums(high)) {
        low = mid + 1
      } else {
        high = mid - 1
      }
    }
    return -1
  }
}
