class Solution {
  def carFleet(target: Int, position: Array[Int], speed: Array[Int]): Int = {
    val cars: Array[Array[Int]] = Array.ofDim[Int](position.length, 2)
    locally {
      var index = 0
      while (index < position.length) {
        cars(index)(0) = position(index)
        cars(index)(1) = speed(index)
        index += 1
      }
    }
    scala.util.Sorting.stableSort(cars, (left: Array[Int], right: Array[Int]) => left(0) > right(0))
    var fleets: Int = 0
    var slowestArrival: Double = -1.0
    for (car <- cars) {
      val duration: Double = (target - car(0)).toDouble / car(1).toDouble
      if (duration > slowestArrival) {
        slowestArrival = duration
        fleets += 1
      }
    }
    return fleets
  }
}
