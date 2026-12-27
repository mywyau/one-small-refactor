class Solution {
  def twoSum(numbers: Array[Int], target: Int): Array[Int] = {
    var left: Int = 0
    var right: Int = numbers.length - 1
    while (left < right) {
      val total: Long = numbers(left).toLong + numbers(right).toLong
      if (total == target.toLong) {
        return Array(left + 1, right + 1)
      }
      if (total < target.toLong) {
        left += 1
      } else {
        right -= 1
      }
    }
    return Array.empty[Int]
  }
}
