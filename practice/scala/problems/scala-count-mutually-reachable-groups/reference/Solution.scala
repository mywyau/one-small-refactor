class Solution {
  def countMutualGroups(locations: Int, roads: Array[Array[Int]]): Int = {
    val outgoing: Array[Array[Int]] = edges(locations, roads, 0, 1)
    val incoming: Array[Array[Int]] = edges(locations, roads, 1, 0)
    val done: Array[Boolean] = Array.ofDim[Boolean](locations)
    val order: Array[Int] = Array.ofDim[Int](locations)
    val count: Array[Int] = Array.ofDim[Int](1)
    locally {
      var location = 0
      while (location < locations) {
        finish(location, outgoing, done, order, count)
        location += 1
      }
    }
    val visited: Array[Boolean] = Array.ofDim[Boolean](locations)
    var groups: Int = 0
    locally {
      var index = locations - 1
      while (index > -1) {
        val entry: Int = order(index)
        if (!visited(entry)) {
          groups += 1
          visit(entry, incoming, visited)
        }
        index -= 1
      }
    }
    return groups
  }

  private def edges(locations: Int, roads: Array[Array[Int]], origin: Int, destination: Int): Array[Array[Int]] = {
    val counts: Array[Int] = Array.ofDim[Int](locations)
    for (road <- roads) {
      counts(road(origin)) += 1
    }
    val adjacent: Array[Array[Int]] = Array.ofDim[Int](locations, 0)
    locally {
      var location = 0
      while (location < locations) {
        adjacent(location) = Array.ofDim[Int](counts(location))
        counts(location) = 0
        location += 1
      }
    }
    for (road <- roads) {
      val location: Int = road(origin)
      adjacent(location)(counts(location)) = road(destination)
      counts(location) += 1
    }
    return adjacent
  }

  private def finish(location: Int, adjacent: Array[Array[Int]], seen: Array[Boolean], order: Array[Int], count: Array[Int]): Unit = {
    if (seen(location)) {
      return
    }
    seen(location) = true
    for (neighbour <- adjacent(location)) {
      finish(neighbour, adjacent, seen, order, count)
    }
    order(count(0)) = location
    count(0) += 1
  }

  private def visit(location: Int, adjacent: Array[Array[Int]], seen: Array[Boolean]): Unit = {
    if (seen(location)) {
      return
    }
    seen(location) = true
    for (neighbour <- adjacent(location)) {
      visit(neighbour, adjacent, seen)
    }
  }
}
