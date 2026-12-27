class Solution {
  def minWindow(s: String, t: String): String = {
    if (t.length == 0 || s.length < t.length) {
      return ""
    }
    val required: Array[Int] = Array.ofDim[Int](128)
    locally {
      var index = 0
      while (index < t.length) {
        required(t(index).toInt) += 1
        index += 1
      }
    }
    var missing: Int = t.length
    var left: Int = 0
    var bestStart: Int = 0
    var bestLength: Int = s.length + 1
    locally {
      var right = 0
      while (right < s.length) {
        val incoming: Int = s(right).toInt
        if (required(incoming) > 0) {
          missing -= 1
        }
        required(incoming) -= 1
        while (missing == 0) {
          if (right - left + 1 < bestLength) {
            bestStart = left
            bestLength = right - left + 1
          }
          val outgoing: Int = s(left).toInt
          left += 1
          required(outgoing) += 1
          if (required(outgoing) > 0) {
            missing += 1
          }
        }
        right += 1
      }
    }
    if (bestLength > s.length) {
      return ""
    }
    return s.substring(bestStart, bestStart + bestLength)
  }
}
