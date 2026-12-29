class Solution {
  def singleNumber(nums: Array[Int]): Int = {
    var once: Int = 0
    var twice: Int = 0
    for (value <- nums) {
      once = (once ^ value) & ~twice
      twice = (twice ^ value) & ~once
    }
    return once
  }
}
