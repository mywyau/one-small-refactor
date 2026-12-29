class Solution {
  def majorityElement(nums: Array[Int]): Int = {
    var candidate: Int = nums(0)
    var balance: Int = 0
    for (value <- nums) {
      if (balance == 0) {
        candidate = value
      }
      if (value == candidate) {
        balance += 1
      } else {
        balance -= 1
      }
    }
    return candidate
  }
}
