class Solution {
  def nextLargerWait(seats: Array[Int]): Array[Int] = {
    val result: Array[Int] = Array.ofDim[Int](seats.length)
    val waiting: Array[Int] = Array.ofDim[Int](seats.length)
    var count: Int = 0
    locally {
      var i = 0
      while (i < seats.length) {
        while (count > 0 && seats(waiting(count - 1)) < seats(i)) {
          count -= 1
          val bus: Int = waiting(count)
          result(bus) = i - bus
        }
        waiting(count) = i
        count += 1
        i += 1
      }
    }
    return result
  }
}
