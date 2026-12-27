class Solution {
  def longestPalindrome(s: String): String = {
    var bestStart: Int = 0
    var bestLength: Int = 0
    locally {
      var center = 0
      while (center < s.length) {
        val odd: Int = palindromeLength(s, center, center)
        val even: Int = palindromeLength(s, center, center + 1)
        val length: Int = math.max(odd, even)
        if (length > bestLength) {
          bestStart = center - (length - 1) / 2
          bestLength = length
        }
        center += 1
      }
    }
    return s.substring(bestStart, bestStart + bestLength)
  }

  private def palindromeLength(s: String, first: Int, last: Int): Int = {
    var left: Int = first
    var right: Int = last
    while (left >= 0 && right < s.length && s(left) == s(right)) {
      left -= 1
      right += 1
    }
    return right - left - 1
  }
}
