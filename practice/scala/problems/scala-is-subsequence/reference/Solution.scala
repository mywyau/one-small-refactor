class Solution {
  def isSubsequence(s: String, t: String): Boolean = {
    var matched: Int = 0
    locally {
      var index = 0
      while (index < t.length) {
        if (matched < s.length && s(matched) == t(index)) {
          matched += 1
        }
        index += 1
      }
    }
    return matched == s.length
  }
}
