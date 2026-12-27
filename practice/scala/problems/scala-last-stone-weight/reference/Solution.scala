class Solution {
  def lastStoneWeight(stones: Array[Int]): Int = {
    val heap: Array[Array[Int]] = Array.ofDim[Int](stones.length, 0)
    var size: Int = 0
    for (stone <- stones) {
      heapPush(heap, size, Array(-stone))
      size += 1
    }
    while (size > 1) {
      val largest: Int = -heapPop(heap, size)(0)
      size -= 1
      val next: Int = -heapPop(heap, size)(0)
      size -= 1
      if (largest > next) {
        heapPush(heap, size, Array(next - largest))
        size += 1
      }
    }
    if (size == 0) {
      return 0
    }
    return -heap(0)(0)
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
