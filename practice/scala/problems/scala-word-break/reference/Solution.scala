import scala.jdk.CollectionConverters.*

class Solution {
  def wordBreak(s: String, wordDict: java.util.List[String]): Boolean = {
    val reachable: Array[Boolean] = Array.ofDim[Boolean](s.length + 1)
    reachable(0) = true
    locally {
      var start = 0
      while (start < s.length) {
        if (reachable(start)) {
          for (word <- wordDict.asScala) {
            val end: Int = start + word.length
            if (end <= s.length && s.substring(start, end) == word) {
              reachable(end) = true
            }
          }
        }
        start += 1
      }
    }
    return reachable(s.length)
  }
}
