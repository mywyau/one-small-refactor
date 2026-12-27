class Solution {
  def findDuplicate(nums: Array[Int]): Int = {
    var slow: Int = nums(0)
    var fast: Int = nums(nums(0))
    while (slow != fast) {
      slow = nums(slow)
      fast = nums(nums(fast))
    }
    var entrance: Int = 0
    while (entrance != slow) {
      entrance = nums(entrance)
      slow = nums(slow)
    }
    return entrance
  }
}
