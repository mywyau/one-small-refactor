class Solution {
  def kSmallestPairs(nums1: Array[Int], nums2: Array[Int], k: Int): Array[Array[Int]] = {
    val result: java.util.List[Array[Int]] = new java.util.ArrayList[Array[Int]]()
    if (nums2.length == 0 || k == 0) {
      return result.toArray(new Array[Array[Int]](result.size()))
    }
    val rows: Int = math.min(k, nums1.length)
    val heap: Array[Array[Long]] = Array.ofDim[Long](rows, 0)
    var size: Int = 0
    locally {
      var index = 0
      while (index < rows) {
        val sumValue: Long = nums1(index).toLong + nums2(0).toLong
        heapPush(heap, size, Array(sumValue, index.toLong, 0))
        size += 1
        index += 1
      }
    }
    while (size > 0 && result.size() < k) {
      val entry: Array[Long] = heapPop(heap, size)
      size -= 1
      val row: Int = entry(1).toInt
      val col: Int = entry(2).toInt
      result.add(Array(nums1(row), nums2(col)))
      if (col + 1 < nums2.length) {
        val sumValue: Long = nums1(row).toLong + nums2(col + 1).toLong
        heapPush(heap, size, Array(sumValue, row.toLong, (col + 1).toLong))
        size += 1
      }
    }
    return result.toArray(new Array[Array[Int]](result.size()))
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
