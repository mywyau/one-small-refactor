class Solution {
  def maxSubarraySumCircular(nums: Array[Int]): Int = {
    var maxEnding: Int = nums(0)
    var minEnding: Int = nums(0)
    var largest: Int = nums(0)
    var smallest: Int = nums(0)
    var total: Int = nums(0)
    locally {
      var index = 1
      while (index < nums.length) {
        val value: Int = nums(index)
        maxEnding = math.max(value, maxEnding + value)
        minEnding = math.min(value, minEnding + value)
        largest = math.max(largest, maxEnding)
        smallest = math.min(smallest, minEnding)
        total += value
        index += 1
      }
    }
    if (largest <= 0) {
      return largest
    }
    return math.max(largest, total - smallest)
  }
}
