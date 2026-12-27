class Solution {
  def characterReplacement(s: String, k: Int): Int = {
    val counts: Array[Int] = Array.ofDim[Int](26)
    var left: Int = 0
    var mostFrequent: Int = 0
    var best: Int = 0
    locally {
      var right = 0
      while (right < s.length) {
        val incoming: Int = s(right).toInt - 'A'.toInt
        counts(incoming) += 1
        mostFrequent = math.max(mostFrequent, counts(incoming))
        while (right - left + 1 - mostFrequent > k) {
          val outgoing: Int = s(left).toInt - 'A'.toInt
          counts(outgoing) -= 1
          left += 1
        }
        best = math.max(best, right - left + 1)
        right += 1
      }
    }
    return best
  }
}
