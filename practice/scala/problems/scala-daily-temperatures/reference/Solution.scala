class Solution {
  def dailyTemperatures(temperatures: Array[Int]): Array[Int] = {
    val days: Int = temperatures.length
    val waits: Array[Int] = Array.ofDim[Int](days)
    val stack: Array[Int] = Array.ofDim[Int](days)
    var size: Int = 0
    locally {
      var day = 0
      while (day < days) {
        while (size > 0 && temperatures(stack(size - 1)) < temperatures(day)) {
          size -= 1
          val earlier: Int = stack(size)
          waits(earlier) = day - earlier
        }
        stack(size) = day
        size += 1
        day += 1
      }
    }
    return waits
  }
}
