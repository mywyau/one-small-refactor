class Solution {
  def lengthOfLIS(nums: Array[Int]): Int = {
    val smallestTails: Array[Int] = Array.ofDim[Int](nums.length)
    var length: Int = 0
    for (value <- nums) {
      var left: Int = 0
      var right: Int = length
      while (left < right) {
        val mid: Int = left + (right - left) / 2
        if (smallestTails(mid) < value) {
          left = mid + 1
        } else {
          right = mid
        }
      }
      smallestTails(left) = value
      if (left == length) {
        length += 1
      }
    }
    return length
  }
}
