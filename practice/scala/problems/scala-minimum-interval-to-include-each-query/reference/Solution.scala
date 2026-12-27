class Solution {
  def minInterval(intervals: Array[Array[Int]], queries: Array[Int]): Array[Int] = {
    val ordered: Array[Array[Int]] = intervals.clone()
    scala.util.Sorting.stableSort(ordered, (left: Array[Int], right: Array[Int]) => left(0) < right(0))
    val indexed: Array[Array[Int]] = Array.ofDim[Int](queries.length, 2)
    locally {
      var index = 0
      while (index < queries.length) {
        indexed(index)(0) = queries(index)
        indexed(index)(1) = index
        index += 1
      }
    }
    scala.util.Sorting.stableSort(indexed, (left: Array[Int], right: Array[Int]) => left(0) < right(0))
    val answers: Array[Int] = Array.ofDim[Int](queries.length)
    val heap: Array[Array[Int]] = Array.ofDim[Int](ordered.length, 0)
    var size: Int = 0
    var current: Int = 0
    for (query <- indexed) {
      val value: Int = query(0)
      while (current < ordered.length && ordered(current)(0) <= value) {
        val end: Int = ordered(current)(1)
        val length: Int = end - ordered(current)(0) + 1
        heapPush(heap, size, Array(length, end))
        size += 1
        current += 1
      }
      while (size > 0 && heap(0)(1) < value) {
        heapPop(heap, size)
        size -= 1
      }
      if (size == 0) {
        answers(query(1)) = -1
      } else {
        answers(query(1)) = heap(0)(0)
      }
    }
    return answers
  }

  private def heapPush(heap: Array[Array[Int]], size: Int, entry: Array[Int]): Unit = {
    var index: Int = size
    while (index > 0) {
      val parent: Int = (index - 1) / 2
      if (heap(parent)(0) <= entry(0)) {
        heap(index) = entry
        return
      }
      heap(index) = heap(parent)
      index = parent
    }
    heap(0) = entry
  }

  private def heapPop(heap: Array[Array[Int]], size: Int): Array[Int] = {
    val smallest: Array[Int] = heap(0)
    val last: Array[Int] = heap(size - 1)
    val remaining: Int = size - 1
    var index: Int = 0
    var child: Int = 1
    while (child < remaining) {
      if (child + 1 < remaining && heap(child + 1)(0) < heap(child)(0)) {
        child += 1
      }
      if (last(0) <= heap(child)(0)) {
        heap(index) = last
        return smallest
      }
      heap(index) = heap(child)
      index = child
      child = 2 * index + 1
    }
    heap(index) = last
    return smallest
  }
}
