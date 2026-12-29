import scala.jdk.CollectionConverters.*

class Solution {
  def reverseWords(s: String): String = {
    val wordsFound: Array[String] = s.trim().split(" +")
    val reversedWords: java.util.List[String] = new java.util.ArrayList[String]()
    locally {
      var index = wordsFound.length - 1
      while (index > -1) {
        reversedWords.add(wordsFound(index))
        index -= 1
      }
    }
    return reversedWords.asScala.mkString(" ")
  }
}
