class Solution {
  def findMaximizedCapital(k: Int, w: Int, profits: Array[Int], capital: Array[Int]): Int = {
    val projects: Array[Array[Int]] = Array.ofDim[Int](profits.length, 2)
    locally {
      var index = 0
      while (index < profits.length) {
        projects(index)(0) = capital(index)
        projects(index)(1) = profits(index)
        index += 1
      }
    }
    scala.util.Sorting.stableSort(projects, (left: Array[Int], right: Array[Int]) => left(0) < right(0))
    val available: Array[Array[Int]] = Array.ofDim[Int](profits.length, 0)
    var size: Int = 0
    var next: Int = 0
    var balance: Int = w
    locally {
      var step = 0
      while (step < k) {
        while (next < projects.length && projects(next)(0) <= balance) {
          heapPush(available, size, Array(-projects(next)(1)))
          size += 1
          next += 1
        }
        if (size == 0) {
          return balance
        }
        val choice: Array[Int] = heapPop(available, size)
        balance -= choice(0)
        size -= 1
        step += 1
      }
    }
    return balance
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
