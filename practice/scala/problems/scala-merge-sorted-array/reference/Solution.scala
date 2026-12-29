class Solution {
  def merge(nums1: Array[Int], m: Int, nums2: Array[Int], n: Int): Unit = {
    var left = m - 1
    var right = n - 1
    var write = m + n - 1

    while (right >= 0) {
      if (left >= 0 && nums1(left) > nums2(right)) {
        nums1(write) = nums1(left)
        left -= 1
      } else {
        nums1(write) = nums2(right)
        right -= 1
      }
      write -= 1
    }
  }
}
