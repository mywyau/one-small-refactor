import scala.collection.mutable

class Solution {
  def wordPattern(pattern: String, s: String): Boolean = {
    val wordsFound: Array[String] = s.split(" +")
    if (pattern.length != wordsFound.length) {
      return false
    }
    val letters: Array[Int] = Array.ofDim[Int](26)
    val positions: mutable.Map[String, Int] = mutable.Map.empty[String, Int]
    locally {
      var index = 0
      while (index < pattern.length) {
        val letter: Int = pattern(index).toInt - 'a'.toInt
        val word: String = wordsFound(index)
        if (letters(letter) != positions.getOrElse(word, 0)) {
          return false
        }
        letters(letter) = index + 1
        positions(word) = index + 1
        index += 1
      }
    }
    return true
  }
}
