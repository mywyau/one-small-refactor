import scala.jdk.CollectionConverters.*

class Solution {
  def fullJustify(words: Array[String], maxWidth: Int): java.util.List[String] = {
    val result: java.util.List[String] = new java.util.ArrayList[String]()
    var first: Int = 0
    while (first < words.length) {
      var end: Int = first + 1
      var letters: Int = words(first).length
      while (end < words.length && letters + words(end).length + end - first <= maxWidth) {
        letters += words(end).length
        end += 1
      }
      val gaps: Int = end - first - 1
      val line: java.util.List[String] = new java.util.ArrayList[String]()
      line.add(words(first))
      if (end == words.length || gaps == 0) {
        locally {
          var index = first + 1
          while (index < end) {
            line.add(" ")
            line.add(words(index))
            index += 1
          }
        }
        line.add((" " * (maxWidth - letters - gaps)))
      } else {
        val spacesNeeded: Int = maxWidth - letters
        locally {
          var index = 0
          while (index < gaps) {
            var width: Int = spacesNeeded / gaps
            if (index < spacesNeeded % gaps) {
              width += 1
            }
            line.add((" " * (width)))
            line.add(words(first + index + 1))
            index += 1
          }
        }
      }
      result.add(line.asScala.mkString(""))
      first = end
    }
    return result
  }
}
