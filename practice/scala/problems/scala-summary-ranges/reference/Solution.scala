class Solution {
  def summaryRanges(nums: Array[Int]): java.util.List[String] = {
    val result: java.util.List[String] = new java.util.ArrayList[String]()
    var start: Int = 0
    while (start < nums.length) {
      var end: Int = start
      while (end + 1 < nums.length && nums(end + 1).toLong == nums(end).toLong + 1) {
        end += 1
      }
      var value: String = nums(start).toString
      if (end > start) {
        value = value + "->" + nums(end).toString
      }
      result.add(value)
      start = end + 1
    }
    return result
  }
}
