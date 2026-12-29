import scala.collection.mutable

class Solution {
  def findSubstring(s: String, words: Array[String]): java.util.List[java.lang.Integer] = {
    val result: java.util.List[java.lang.Integer] = new java.util.ArrayList[java.lang.Integer]()
    if (words.length == 0) {
      return result
    }
    val width: Int = words(0).length
    val required: mutable.Map[String, Int] = mutable.Map.empty[String, Int]
    for (word <- words) {
      required(word) = required.getOrElse(word, 0) + 1
    }
    locally {
      var offset = 0
      while (offset < width) {
        var left: Int = offset
        var right: Int = offset
        var count: Int = 0
        var seen: mutable.Map[String, Int] = mutable.Map.empty[String, Int]
        while (right + width <= s.length) {
          val incoming: String = s.substring(right, right + width)
          right += width
          if (required.getOrElse(incoming, 0) == 0) {
            left = right
            count = 0
            seen = mutable.Map.empty[String, Int]
          } else {
            seen(incoming) = seen.getOrElse(incoming, 0) + 1
            count += 1
            while (seen.getOrElse(incoming, 0) > required.getOrElse(incoming, 0)) {
              val outgoing: String = s.substring(left, left + width)
              seen(outgoing) = seen.getOrElse(outgoing, 0) - 1
              left += width
              count -= 1
            }
            if (count == words.length) {
              result.add(left)
            }
          }
        }
        offset += 1
      }
    }
    return result
  }
}
