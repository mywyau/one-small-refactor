class Solution {
  def countSubstrings(s: String): Int = {
    var count: Int = 0
    locally {
      var center = 0
      while (center < s.length) {
        count += expand(s, center, center)
        count += expand(s, center, center + 1)
        center += 1
      }
    }
    return count
  }

  private def expand(s: String, first: Int, last: Int): Int = {
    var left: Int = first
    var right: Int = last
    var count: Int = 0
    while (left >= 0 && right < s.length && s(left) == s(right)) {
      count += 1
      left -= 1
      right += 1
    }
    return count
  }
}
