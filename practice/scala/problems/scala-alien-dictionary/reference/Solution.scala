class Solution {
  def alienOrder(words: Array[String]): String = {
    val zero: Int = 'a'.toInt
    val seen: Array[Boolean] = Array.ofDim[Boolean](26)
    val edges: Array[Array[Boolean]] = Array.ofDim[Boolean](26, 26)
    val incoming: Array[Int] = Array.ofDim[Int](26)
    var total: Int = 0
    for (word <- words) {
      locally {
        var index = 0
        while (index < word.length) {
          val letter: Int = word(index).toInt - zero
          if (!seen(letter)) {
            seen(letter) = true
            total += 1
          }
          index += 1
        }
      }
    }
    locally {
      var index = 1
      while (index < words.length) {
        val first: String = words(index - 1)
        val second: String = words(index)
        var shared: Int = 0
        val width: Int = math.min(first.length, second.length)
        while (shared < width && first(shared) == second(shared)) {
          shared += 1
        }
        if (shared == width) {
          if (first.length > second.length) {
            return ""
          }
        } else {
          val earlier: Int = first(shared).toInt - zero
          val later: Int = second(shared).toInt - zero
          if (!edges(earlier)(later)) {
            edges(earlier)(later) = true
            incoming(later) += 1
          }
        }
        index += 1
      }
    }
    val queue: Array[Int] = Array.ofDim[Int](total)
    var next: Int = 0
    locally {
      var letter = 0
      while (letter < 26) {
        if (seen(letter) && incoming(letter) == 0) {
          queue(next) = letter
          next += 1
        }
        letter += 1
      }
    }
    var read: Int = 0
    val result: Array[Char] = Array.ofDim[Char](total)
    while (read < next) {
      val letter: Int = queue(read)
      result(read) = (zero + letter).toChar
      read += 1
      locally {
        var later = 0
        while (later < 26) {
          if (edges(letter)(later)) {
            incoming(later) -= 1
            if (incoming(later) == 0) {
              queue(next) = later
              next += 1
            }
          }
          later += 1
        }
      }
    }
    if (next != total) {
      return ""
    }
    return new String(result, 0, result.length - 0)
  }
}
