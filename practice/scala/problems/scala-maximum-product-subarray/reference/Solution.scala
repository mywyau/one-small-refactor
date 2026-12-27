class Solution {
  def maxProduct(nums: Array[Int]): Int = {
    var smallest: Int = nums(0)
    var largest: Int = nums(0)
    var best: Int = nums(0)
    locally {
      var index = 1
      while (index < nums.length) {
        val value: Int = nums(index)
        val withSmallest: Int = smallest * value
        val withLargest: Int = largest * value
        smallest = math.min(value, math.min(withSmallest, withLargest))
        largest = math.max(value, math.max(withSmallest, withLargest))
        best = math.max(best, largest)
        index += 1
      }
    }
    return best
  }
}
