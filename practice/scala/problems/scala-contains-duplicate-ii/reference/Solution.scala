import scala.collection.mutable

class Solution {
  def containsNearbyDuplicate(nums: Array[Int], k: Int): Boolean = {
    val positions: mutable.Map[Int, Int] = mutable.Map.empty[Int, Int]
    locally {
      var index = 0
      while (index < nums.length) {
        val previous: Int = positions.getOrElse(nums(index), 0)
        if (previous > 0 && index + 1 - previous <= k) {
          return true
        }
        positions(nums(index)) = index + 1
        index += 1
      }
    }
    return false
  }
}
