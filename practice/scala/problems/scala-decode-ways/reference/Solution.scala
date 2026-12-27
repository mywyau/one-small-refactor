class Solution {
  def numDecodings(s: String): Int = {
    if (s.length == 0) {
      return 0
    }
    var suffix: Int = 1
    var nextSuffix: Int = 0
    locally {
      var index = s.length - 1
      while (index > -1) {
        var ways: Int = 0
        if (s(index) != '0') {
          ways = suffix
          if (index + 1 < s.length) {
            val second: Char = s(index + 1)
            if (s(index) == '1' || s(index) == '2' && second <= '6') {
              ways += nextSuffix
            }
          }
        }
        nextSuffix = suffix
        suffix = ways
        index -= 1
      }
    }
    return suffix
  }
}
