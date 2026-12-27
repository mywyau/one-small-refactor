class Solution {
  def kClosest(points: Array[Array[Int]], k: Int): Array[Array[Int]] = {
    if (k == 0) {
      return Array.empty[Array[Int]]
    }
    val heap: Array[Array[Long]] = Array.ofDim[Long](k, 0)
    var size: Int = 0
    locally {
      var index = 0
      while (index < points.length) {
        val x: Long = points(index)(0).toLong
        val y: Long = points(index)(1).toLong
        val distance: Long = x * x + y * y
        if (size < k) {
          heapPush(heap, size, Array(-distance, index.toLong))
          size += 1
        } else if (-distance > heap(0)(0)) {
          heapPop(heap, size)
          heapPush(heap, size - 1, Array(-distance, index.toLong))
        }
        index += 1
      }
    }
    val nearest: Array[Array[Int]] = Array.ofDim[Int](k, 0)
    locally {
      var index = 0
      while (index < k) {
        nearest(index) = points(heap(index)(1).toInt)
        index += 1
      }
    }
    return nearest
  }

  private def heapPush(heap: Array[Array[Long]], size: Int, entry: Array[Long]): Unit = {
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

  private def heapPop(heap: Array[Array[Long]], size: Int): Array[Long] = {
    val smallest: Array[Long] = heap(0)
    val last: Array[Long] = heap(size - 1)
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
