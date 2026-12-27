import scala.collection.mutable

class Solution {
  def isNStraightHand(hand: Array[Int], groupSize: Int): Boolean = {
    if (groupSize <= 0 || hand.length % groupSize != 0) {
      return false
    }
    val values: Array[Int] = hand.clone()
    scala.util.Sorting.quickSort(values)
    val frequency: mutable.Map[Int, Int] = mutable.Map.empty[Int, Int]
    for (value <- values) {
      frequency(value) = frequency.getOrElse(value, 0) + 1
    }
    locally {
      val iterator = values.iterator
      while (iterator.hasNext) {
        val first = iterator.next()
        if (frequency.getOrElse(first, 0) > 0) {
          locally {
            var offset = 0
            while (offset < groupSize) {
              val value: Int = first + offset
              val available: Int = frequency.getOrElse(value, 0)
              if (available == 0) {
                return false
              }
              frequency(value) = available - 1
              offset += 1
            }
          }
        }
      }
    }
    return true
  }
}
