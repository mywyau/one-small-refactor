class Solution {
  def missingNumber(nums: Array[Int]): Int = {
    var missing: Int = nums.length
    locally {
      var index = 0
      while (index < nums.length) {
        missing ^= index ^ nums(index)
        index += 1
      }
    }
    return missing
  }
}
