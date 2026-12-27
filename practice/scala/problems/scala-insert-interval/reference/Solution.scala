class Solution {
  def insert(intervals: Array[Array[Int]], newInterval: Array[Int]): Array[Array[Int]] = {
    val result: Array[Array[Int]] = Array.ofDim[Int](intervals.length + 1, 0)
    var read: Int = 0
    var count: Int = 0
    var start: Int = newInterval(0)
    var end: Int = newInterval(1)
    while (read < intervals.length && intervals(read)(1) < start) {
      result(count) = intervals(read)
      read += 1
      count += 1
    }
    while (read < intervals.length && intervals(read)(0) <= end) {
      start = math.min(start, intervals(read)(0))
      end = math.max(end, intervals(read)(1))
      read += 1
    }
    result(count) = Array(start, end)
    count += 1
    while (read < intervals.length) {
      result(count) = intervals(read)
      count += 1
      read += 1
    }
    return result.take(count)
  }
}
