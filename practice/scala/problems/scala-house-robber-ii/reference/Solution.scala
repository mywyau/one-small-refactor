class Solution {
  def rob(nums: Array[Int]): Int = {
    if (nums.length == 0) {
      return 0
    }
    if (nums.length == 1) {
      return nums(0)
    }
    return math.max(robRange(nums, 0, nums.length - 1), robRange(nums, 1, nums.length))
  }

  private def robRange(nums: Array[Int], start: Int, end: Int): Int = {
    var twoBack: Int = 0
    var oneBack: Int = 0
    locally {
      var house = start
      while (house < end) {
        val best: Int = math.max(oneBack, twoBack + nums(house))
        twoBack = oneBack
        oneBack = best
        house += 1
      }
    }
    return oneBack
  }
}
