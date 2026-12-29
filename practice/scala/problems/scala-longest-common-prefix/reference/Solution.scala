class Solution {
  def longestCommonPrefix(strs: Array[String]): String = {
    var shortest: Int = strs(0).length
    for (word <- strs) {
      val limit: Int = math.min(shortest, word.length)
      var shared: Int = 0
      while (shared < limit && strs(0)(shared) == word(shared)) {
        shared += 1
      }
      shortest = shared
    }
    return strs(0).substring(0, shortest)
  }
}
