class Solution {
  def mergeTriplets(triplets: Array[Array[Int]], target: Array[Int]): Boolean = {
    var first: Boolean = false
    var second: Boolean = false
    var third: Boolean = false
    for (triple <- triplets) {
      if (triple(0) <= target(0) && triple(1) <= target(1) && triple(2) <= target(2)) {
        first = first || triple(0) == target(0)
        second = second || triple(1) == target(1)
        third = third || triple(2) == target(2)
      }
    }
    return first && second && third
  }
}
