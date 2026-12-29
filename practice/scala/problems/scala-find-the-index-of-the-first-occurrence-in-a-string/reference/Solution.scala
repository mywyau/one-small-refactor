class Solution {
  def strStr(haystack: String, needle: String): Int = {
    if (needle.length == 0) {
      return 0
    }
    val fallback: Array[Int] = Array.ofDim[Int](needle.length)
    var matched: Int = 0
    locally {
      var index = 1
      while (index < needle.length) {
        while (matched > 0 && needle(index) != needle(matched)) {
          matched = fallback(matched - 1)
        }
        if (needle(index) == needle(matched)) {
          matched += 1
        }
        fallback(index) = matched
        index += 1
      }
    }
    matched = 0
    locally {
      var index = 0
      while (index < haystack.length) {
        while (matched > 0 && haystack(index) != needle(matched)) {
          matched = fallback(matched - 1)
        }
        if (haystack(index) == needle(matched)) {
          matched += 1
          if (matched == needle.length) {
            return index - matched + 1
          }
        }
        index += 1
      }
    }
    return -1
  }
}
