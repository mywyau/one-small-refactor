import scala.jdk.CollectionConverters.*

class Solution {
  def findWords(board: Array[Array[Char]], words: Array[String]): java.util.List[String] = {
    if (board.length == 0 || board(0).length == 0) {
      return new java.util.ArrayList[String]()
    }
    var capacity: Int = 1
    for (word <- words) {
      capacity += word.length
    }
    val children: Array[Array[Int]] = Array.ofDim[Int](capacity, 26)
    val wordIndex: Array[Int] = Array.ofDim[Int](capacity)
    var nextNode: Int = 1
    locally {
      var index = 0
      while (index < words.length) {
        var current: Int = 0
        val word: String = words(index)
        locally {
          var position = 0
          while (position < word.length) {
            val letter: Int = word(position).toInt - 'a'.toInt
            if (children(current)(letter) == 0) {
              children(current)(letter) = nextNode
              nextNode += 1
            }
            current = children(current)(letter)
            position += 1
          }
        }
        wordIndex(current) = index + 1
        index += 1
      }
    }
    val result: Array[String] = Array.ofDim[String](words.length)
    val count: Array[Int] = Array.ofDim[Int](1)
    val directions: Array[Int] = Array(1, 0, -1, 0, 1)
    locally {
      var row = 0
      while (row < board.length) {
        locally {
          var column = 0
          while (column < board(0).length) {
            search(board, words, children, wordIndex, directions, result, count, row, column, 0)
            column += 1
          }
        }
        row += 1
      }
    }
    return result.take(count(0)).toList.asJava
  }

  private def search(board: Array[Array[Char]], words: Array[String], children: Array[Array[Int]], wordIndex: Array[Int], directions: Array[Int], result: Array[String], count: Array[Int], row: Int, column: Int, parent: Int): Unit = {
    val letter: Char = board(row)(column)
    if (letter == '#') {
      return
    }
    val nextNode: Int = children(parent)(letter.toInt - 'a'.toInt)
    if (nextNode == 0) {
      return
    }
    if (wordIndex(nextNode) > 0) {
      result(count(0)) = words(wordIndex(nextNode) - 1)
      count(0) += 1
      wordIndex(nextNode) = 0
    }
    board(row)(column) = '#'
    locally {
      var direction = 0
      while (direction < 4) {
        val r: Int = row + directions(direction)
        val c: Int = column + directions(direction + 1)
        if (r >= 0 && r < board.length && c >= 0 && c < board(0).length) {
          search(board, words, children, wordIndex, directions, result, count, r, c, nextNode)
        }
        direction += 1
      }
    }
    board(row)(column) = letter
  }
}
