import scala.collection.mutable

class Solution {
  def calcEquation(equations: java.util.List[java.util.List[String]], values: Array[Double], queries: java.util.List[java.util.List[String]]): Array[Double] = {
    val indices: mutable.Map[String, Int] = mutable.Map.empty[String, Int]
    val capacity: Int = 2 * equations.size() + 1
    val edges: Array[Array[Double]] = Array.ofDim[Double](capacity, capacity)
    var nextIndex: Int = 1
    locally {
      var index = 0
      while (index < equations.size()) {
        val first: String = equations.get(index).get(0)
        val second: String = equations.get(index).get(1)
        if (indices.getOrElse(first, 0) == 0) {
          indices(first) = nextIndex
          nextIndex += 1
        }
        if (indices.getOrElse(second, 0) == 0) {
          indices(second) = nextIndex
          nextIndex += 1
        }
        val a: Int = indices.getOrElse(first, 0)
        val b: Int = indices.getOrElse(second, 0)
        edges(a)(b) = values(index)
        edges(b)(a) = 1.0 / values(index)
        index += 1
      }
    }
    val result: Array[Double] = Array.ofDim[Double](queries.size())
    locally {
      var index = 0
      while (index < queries.size()) {
        val origin: Int = indices.getOrElse(queries.get(index).get(0), 0)
        val target: Int = indices.getOrElse(queries.get(index).get(1), 0)
        result(index) = -1.0
        if (origin > 0 && target > 0) {
          val visited: Array[Boolean] = Array.ofDim[Boolean](nextIndex)
          result(index) = ratio(edges, visited, origin, target)
        }
        index += 1
      }
    }
    return result
  }

  private def ratio(edges: Array[Array[Double]], visited: Array[Boolean], current: Int, target: Int): Double = {
    if (current == target) {
      return 1.0
    }
    visited(current) = true
    locally {
      var neighbour = 1
      while (neighbour < visited.length) {
        if (!visited(neighbour) && edges(current)(neighbour) > 0.0) {
          val remainder: Double = ratio(edges, visited, neighbour, target)
          if (remainder > 0.0) {
            return edges(current)(neighbour) * remainder
          }
        }
        neighbour += 1
      }
    }
    return -1.0
  }
}
