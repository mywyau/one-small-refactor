class Solution {
  def minMeetingRooms(intervals: Array[Array[Int]]): Int = {
    val starts: Array[Int] = Array.ofDim[Int](intervals.length)
    val ends: Array[Int] = Array.ofDim[Int](intervals.length)
    var count: Int = 0
    for (interval <- intervals) {
      if (interval(0) < interval(1)) {
        starts(count) = interval(0)
        ends(count) = interval(1)
        count += 1
      }
    }
    val sortedStarts: Array[Int] = starts.take(count)
    val sortedEnds: Array[Int] = ends.take(count)
    scala.util.Sorting.quickSort(sortedStarts)
    scala.util.Sorting.quickSort(sortedEnds)
    var peak: Int = 0
    var active: Int = 0
    var ending: Int = 0
    for (start <- sortedStarts) {
      while (ending < count && sortedEnds(ending) <= start) {
        active -= 1
        ending += 1
      }
      active += 1
      peak = math.max(peak, active)
    }
    return peak
  }
}
