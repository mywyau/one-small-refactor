class Solution {
  def canAttendMeetings(intervals: Array[Array[Int]]): Boolean = {
    val ordered: Array[Array[Int]] = intervals.clone()
    scala.util.Sorting.stableSort(ordered, (left: Array[Int], right: Array[Int]) => left(0) < right(0))
    locally {
      var index = 1
      while (index < ordered.length) {
        if (ordered(index)(0) < ordered(index - 1)(1)) {
          return false
        }
        index += 1
      }
    }
    return true
  }
}
