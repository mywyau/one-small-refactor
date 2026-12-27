class Solution {
  def findCheapestPrice(n: Int, flights: Array[Array[Int]], src: Int, dst: Int, k: Int): Int = {
    var costs: Array[Int] = Array.ofDim[Int](n)
    locally {
      var airport = 0
      while (airport < n) {
        costs(airport) = -1
        airport += 1
      }
    }
    costs(src) = 0
    locally {
      var step = 0
      while (step < k + 1) {
        val next: Array[Int] = costs.clone()
        for (flight <- flights) {
          val origin: Int = flight(0)
          val destination: Int = flight(1)
          if (costs(origin) >= 0) {
            val candidate: Int = costs(origin) + flight(2)
            if (next(destination) == -1 || candidate < next(destination)) {
              next(destination) = candidate
            }
          }
        }
        costs = next
        step += 1
      }
    }
    return costs(dst)
  }
}
