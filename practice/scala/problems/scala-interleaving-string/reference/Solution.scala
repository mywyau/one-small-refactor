class Solution {
  def isInterleave(s1: String, s2: String, s3: String): Boolean = {
    if (s1.length + s2.length != s3.length) {
      return false
    }
    val possible: Array[Boolean] = Array.ofDim[Boolean](s2.length + 1)
    possible(0) = true
    locally {
      var i = 1
      while (i < s2.length + 1) {
        possible(i) = possible(i - 1) && s2(i - 1) == s3(i - 1)
        i += 1
      }
    }
    locally {
      var first = 1
      while (first < s1.length + 1) {
        possible(0) = possible(0) && s1(first - 1) == s3(first - 1)
        locally {
          var second = 1
          while (second < s2.length + 1) {
            val desired: Char = s3(first + second - 1)
            possible(second) = possible(second) && s1(first - 1) == desired || possible(second - 1) && s2(second - 1) == desired
            second += 1
          }
        }
        first += 1
      }
    }
    return possible(s2.length)
  }
}
