class Solution {
  def findMedianSortedArrays(nums1: Array[Int], nums2: Array[Int]): Double = {
    if (nums1.length > nums2.length) {
      return findMedianSortedArrays(nums2, nums1)
    }
    val leftSize: Int = (nums1.length + nums2.length + 1) / 2
    var low: Int = 0
    var high: Int = nums1.length
    while (low <= high) {
      val partition1: Int = low + (high - low) / 2
      val partition2: Int = leftSize - partition1
      var left1: Int = -2147483647 - 1
      var left2: Int = -2147483647 - 1
      var right1: Int = 2147483647
      var right2: Int = 2147483647
      if (partition1 > 0) {
        left1 = nums1(partition1 - 1)
      }
      if (partition2 > 0) {
        left2 = nums2(partition2 - 1)
      }
      if (partition1 < nums1.length) {
        right1 = nums1(partition1)
      }
      if (partition2 < nums2.length) {
        right2 = nums2(partition2)
      }
      if (left1 > right2) {
        high = partition1 - 1
      } else if (left2 > right1) {
        low = partition1 + 1
      } else {
        val lower: Int = math.max(left1, left2)
        if ((nums1.length + nums2.length) % 2 != 0) {
          return lower.toDouble
        }
        val upper: Int = math.min(right1, right2)
        return (lower.toDouble + upper.toDouble) / 2.0
      }
    }
    return 0.0
  }
}
