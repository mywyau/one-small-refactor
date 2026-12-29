class Solution {
  def findMinArrowShots(points: Array[Array[Int]]): Int = {
    if (points.length == 0) {
      return 0
    }
    val intervals: Array[Array[Int]] = points.clone()
    scala.util.Sorting.stableSort(intervals, (left: Array[Int], right: Array[Int]) => left(1) < right(1))
    var arrows: Int = 1
    var position: Int = intervals(0)(1)
    locally {
      var index = 1
      while (index < intervals.length) {
        if (intervals(index)(0) > position) {
          position = intervals(index)(1)
          arrows += 1
        }
        index += 1
      }
    }
    return arrows
  }
}
