import scala.collection.mutable

class Solution {
  def countMatchingWeights(north: Array[Int], south: Array[Int], east: Array[Int], west: Array[Int], target: Int): Int = {
    val pairCounts: mutable.Map[Int, Int] = mutable.Map.empty[Int, Int]
    for (first <- north) {
      for (second <- south) {
        val weight: Int = first + second
        pairCounts(weight) = pairCounts.getOrElse(weight, 0) + 1
      }
    }
    var result: Int = 0
    for (first <- east) {
      for (second <- west) {
        val needed: Int = target - first - second
        result += pairCounts.getOrElse(needed, 0)
      }
    }
    return result
  }
}
