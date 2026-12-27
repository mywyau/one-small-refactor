class Solution {
  def scheduleTasks(tasks: Int, prerequisites: Array[Array[Int]]): Array[Int] = {
    val incoming: Array[Int] = Array.ofDim[Int](tasks)
    val outgoing: Array[Int] = Array.ofDim[Int](tasks)
    for (pair <- prerequisites) {
      incoming(pair(0)) += 1
      outgoing(pair(1)) += 1
    }
    val dependents: Array[Array[Int]] = Array.ofDim[Int](tasks, 0)
    locally {
      var task = 0
      while (task < tasks) {
        dependents(task) = Array.ofDim[Int](outgoing(task))
        outgoing(task) = 0
        task += 1
      }
    }
    for (pair <- prerequisites) {
      val prerequisite: Int = pair(1)
      dependents(prerequisite)(outgoing(prerequisite)) = pair(0)
      outgoing(prerequisite) += 1
    }
    val ready: Array[Array[Int]] = Array.ofDim[Int](tasks, 0)
    var size: Int = 0
    locally {
      var task = 0
      while (task < tasks) {
        if (incoming(task) == 0) {
          heapPush(ready, size, Array(task))
          size += 1
        }
        task += 1
      }
    }
    val order: Array[Int] = Array.ofDim[Int](tasks)
    var count: Int = 0
    while (size > 0) {
      val task: Int = heapPop(ready, size)(0)
      size -= 1
      order(count) = task
      count += 1
      for (dependent <- dependents(task)) {
        incoming(dependent) -= 1
        if (incoming(dependent) == 0) {
          heapPush(ready, size, Array(dependent))
          size += 1
        }
      }
    }
    if (count != tasks) {
      return Array.empty[Int]
    }
    return order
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
