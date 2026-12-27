class Solution {
  def peakOccupancy(visits: Array[Array[Int]]): Int = {
    val events: Array[Array[Int]] = Array.ofDim[Int](visits.length * 2, 2)
    var count: Int = 0
    for (visit <- visits) {
      if (visit(0) < visit(1)) {
        events(count)(0) = visit(0)
        events(count)(1) = 1
        events(count + 1)(0) = visit(1)
        events(count + 1)(1) = -1
        count += 2
      }
    }
    val ordered: Array[Array[Int]] = events.take(count)
    scala.util.Sorting.stableSort(ordered, (left: Array[Int], right: Array[Int]) => left(0) < right(0))
    var current: Int = 0
    var peak: Int = 0
    var i: Int = 0
    while (i < count) {
      val time: Int = ordered(i)(0)
      while (i < count && ordered(i)(0) == time) {
        current += ordered(i)(1)
        i += 1
      }
      peak = math.max(peak, current)
    }
    return peak
  }
}
