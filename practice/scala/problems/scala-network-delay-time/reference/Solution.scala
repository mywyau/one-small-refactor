class Solution {
  def networkDelayTime(times: Array[Array[Int]], n: Int, k: Int): Int = {
    val distances: Array[Long] = shortestPaths(n + 1, times, k)
    var delay: Long = 0
    locally {
      var nodeIndex = 1
      while (nodeIndex < n + 1) {
        if (distances(nodeIndex) < 0) {
          return -1
        }
        delay = math.max(delay, distances(nodeIndex))
        nodeIndex += 1
      }
    }
    return delay.toInt
  }

  private def shortestPaths(locations: Int, roads: Array[Array[Int]], start: Int): Array[Long] = {
    val distances: Array[Long] = Array.ofDim[Long](locations)
    val firstEdge: Array[Int] = Array.ofDim[Int](locations)
    val nextEdge: Array[Int] = Array.ofDim[Int](roads.length)
    locally {
      var location = 0
      while (location < locations) {
        distances(location) = -1
        firstEdge(location) = -1
        location += 1
      }
    }
    locally {
      var edge = 0
      while (edge < roads.length) {
        val origin: Int = roads(edge)(0)
        nextEdge(edge) = firstEdge(origin)
        firstEdge(origin) = edge
        edge += 1
      }
    }
    distances(start) = 0
    val frontier: Array[Array[Long]] = Array.ofDim[Long](roads.length + 1, 0)
    heapPush(frontier, 0, Array(0, start.toLong))
    var size: Int = 1
    while (size > 0) {
      val entry: Array[Long] = heapPop(frontier, size)
      size -= 1
      val distance: Long = entry(0)
      val location: Int = entry(1).toInt
      if (distance == distances(location)) {
        var edge: Int = firstEdge(location)
        while (edge != -1) {
          val destination: Int = roads(edge)(1)
          val candidate: Long = distance + roads(edge)(2).toLong
          if (distances(destination) < 0 || candidate < distances(destination)) {
            distances(destination) = candidate
            heapPush(frontier, size, Array(candidate, destination.toLong))
            size += 1
          }
          edge = nextEdge(edge)
        }
      }
    }
    return distances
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
