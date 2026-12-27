class Solution {
  def minCostConnectPoints(points: Array[Array[Int]]): Int = {
    if (points.length == 0) {
      return 0
    }
    val added: Array[Boolean] = Array.ofDim[Boolean](points.length)
    val cheapest: Array[Int] = Array.ofDim[Int](points.length)
    locally {
      var index = 1
      while (index < points.length) {
        cheapest(index) = 2147483647
        index += 1
      }
    }
    var total: Int = 0
    locally {
      var step = 0
      while (step < points.length) {
        var nearest: Int = -1
        locally {
          var index = 0
          while (index < points.length) {
            if (!added(index) && (nearest < 0 || cheapest(index) < cheapest(nearest))) {
              nearest = index
            }
            index += 1
          }
        }
        added(nearest) = true
        total += cheapest(nearest)
        locally {
          var index = 0
          while (index < points.length) {
            if (!added(index)) {
              val distance: Int = math.abs(points(nearest)(0) - points(index)(0)) + math.abs(points(nearest)(1) - points(index)(1))
              cheapest(index) = math.min(cheapest(index), distance)
            }
            index += 1
          }
        }
        step += 1
      }
    }
    return total
  }
}
