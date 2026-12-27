class Solution {
  def minimumCableCost(stationCount: Int, cables: Array[Array[Int]]): Int = {
    if (stationCount <= 1) {
      return 0
    }
    val ordered: Array[Array[Int]] = cables.clone()
    scala.util.Sorting.stableSort(ordered, (left: Array[Int], right: Array[Int]) => left(2) < right(2))
    val parents: Array[Int] = Array.ofDim[Int](stationCount)
    val sizes: Array[Int] = Array.ofDim[Int](stationCount)
    locally {
      var station = 0
      while (station < stationCount) {
        parents(station) = station
        sizes(station) = 1
        station += 1
      }
    }
    var connected: Int = 0
    var total: Int = 0
    locally {
      val iterator = ordered.iterator
      while (iterator.hasNext) {
        val cable = iterator.next()
        val left: Int = find(parents, cable(0))
        val right: Int = find(parents, cable(1))
        if (left != right) {
          total += cable(2)
          connected += 1
          if (connected == stationCount - 1) {
            return total
          }
          if (sizes(left) < sizes(right)) {
            parents(left) = right
            sizes(right) += sizes(left)
          } else {
            parents(right) = left
            sizes(left) += sizes(right)
          }
        }
      }
    }
    return -1
  }

  private def find(parents: Array[Int], station: Int): Int = {
    var root: Int = station
    while (parents(root) != root) {
      parents(root) = parents(parents(root))
      root = parents(root)
    }
    return root
  }
}
