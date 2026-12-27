class Solution {
  def minEatingSpeed(piles: Array[Int], h: Int): Int = {
    var low: Int = 1
    var high: Int = 1
    for (pile <- piles) {
      high = math.max(high, pile)
    }
    while (low < high) {
      val speed: Int = low + (high - low) / 2
      var hours: Long = 0
      for (pile <- piles) {
        hours += ((pile - 1) / speed + 1).toLong
      }
      if (hours > h.toLong) {
        low = speed + 1
      } else {
        high = speed
      }
    }
    return low
  }
}
