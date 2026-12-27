import scala.collection.mutable
import scala.jdk.CollectionConverters.*

class Solution {
  def ladderLength(beginWord: String, endWord: String, wordList: java.util.List[String]): Int = {
    if (beginWord == endWord) {
      return 1
    }
    val unused: mutable.Map[String, Int] = mutable.Map.empty[String, Int]
    for (word <- wordList.asScala) {
      unused(word) = 1
    }
    if (unused.getOrElse(endWord, 0) == 0) {
      return 0
    }
    unused(beginWord) = 0
    val queue: Array[String] = Array.ofDim[String](wordList.size() + 1)
    queue(0) = beginWord
    val layers: Array[Int] = Array.ofDim[Int](queue.length)
    layers(0) = 1
    var read: Int = 0
    var next: Int = 1
    while (read < next) {
      val word: String = queue(read)
      val length: Int = layers(read)
      read += 1
      locally {
        var index = 0
        while (index < word.length) {
          val before: String = word.substring(0, index)
          val after: String = word.substring(index + 1, word.length)
          locally {
            var letter = 0
            while (letter < 26) {
              val candidate: String = before + ('a'.toInt + letter).toChar.toString + after
              if (unused.getOrElse(candidate, 0) != 0) {
                if (candidate == endWord) {
                  return length + 1
                }
                unused(candidate) = 0
                queue(next) = candidate
                layers(next) = length + 1
                next += 1
              }
              letter += 1
            }
          }
          index += 1
        }
      }
    }
    return 0
  }
}
