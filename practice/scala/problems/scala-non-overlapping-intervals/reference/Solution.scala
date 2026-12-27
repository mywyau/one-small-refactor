class Solution {
  def eraseOverlapIntervals(intervals: Array[Array[Int]]): Int = {
    if (intervals.length == 0) {
      return 0
    }
    val ordered: Array[Array[Int]] = intervals.clone()
    scala.util.Sorting.stableSort(ordered, (left: Array[Int], right: Array[Int]) => left(1) < right(1))
    var end: Int = ordered(0)(1)
    var removed: Int = 0
    locally {
      var index = 1
      while (index < ordered.length) {
        if (ordered(index)(0) < end) {
          removed += 1
        } else {
          end = ordered(index)(1)
        }
        index += 1
      }
    }
    return removed
  }
}
