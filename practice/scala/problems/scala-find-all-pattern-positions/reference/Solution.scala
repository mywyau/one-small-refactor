import scala.jdk.CollectionConverters.*

class Solution {
  def patternPositions(text: String, pattern: String): Array[Int] = {
    if (pattern.length == 0) {
      return Array.empty[Int]
    }
    val fallback: Array[Int] = Array.ofDim[Int](pattern.length)
    var matched: Int = 0
    locally {
      var index = 1
      while (index < pattern.length) {
        while (matched > 0 && pattern(matched) != pattern(index)) {
          matched = fallback(matched - 1)
        }
        if (pattern(matched) == pattern(index)) {
          matched += 1
        }
        fallback(index) = matched
        index += 1
      }
    }
    matched = 0
    val positions: java.util.List[java.lang.Integer] = new java.util.ArrayList[java.lang.Integer]()
    locally {
      var index = 0
      while (index < text.length) {
        while (matched > 0 && pattern(matched) != text(index)) {
          matched = fallback(matched - 1)
        }
        if (pattern(matched) == text(index)) {
          matched += 1
        }
        if (matched == pattern.length) {
          positions.add(index - pattern.length + 1)
          matched = fallback(matched - 1)
        }
        index += 1
      }
    }
    return positions.asScala.iterator.map(_.intValue()).toArray
  }
}
