class Solution {
  def maxSlidingWindow(nums: Array[Int], k: Int): Array[Int] = {
    if (k <= 0 || k > nums.length) {
      return Array.empty[Int]
    }
    val result: Array[Int] = Array.ofDim[Int](nums.length - k + 1)
    val deque: Array[Int] = Array.ofDim[Int](nums.length)
    var front: Int = 0
    var back: Int = 0
    locally {
      var index = 0
      while (index < nums.length) {
        if (front < back && deque(front) <= index - k) {
          front += 1
        }
        while (front < back && nums(deque(back - 1)) <= nums(index)) {
          back -= 1
        }
        deque(back) = index
        back += 1
        if (index + 1 >= k) {
          result(index - k + 1) = nums(deque(front))
        }
        index += 1
      }
    }
    return result
  }
}
