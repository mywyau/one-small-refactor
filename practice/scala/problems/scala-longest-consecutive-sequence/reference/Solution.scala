class Solution {
  def longestConsecutive(nums: Array[Int]): Int = {
    val values = nums.toSet
    val starts = values.iterator.filter(value => value == Int.MinValue || !values.contains(value - 1))
    starts.map { start =>
      var end = start
      while (end != Int.MaxValue && values.contains(end + 1)) {
        end += 1
      }
      end - start + 1
    }.maxOption.getOrElse(0)
  }
}
