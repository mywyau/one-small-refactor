class Solution {
  def exist(board: Array[Array[Char]], word: String): Boolean = {
    if (word.length == 0) {
      return true
    }
    if (board.length == 0 || board(0).length == 0) {
      return false
    }
    val visited: Array[Array[Boolean]] = Array.ofDim[Boolean](board.length, board(0).length)
    locally {
      var row = 0
      while (row < board.length) {
        locally {
          var column = 0
          while (column < board(0).length) {
            if (search(board, visited, word, row, column, 0)) {
              return true
            }
            column += 1
          }
        }
        row += 1
      }
    }
    return false
  }

  private def search(board: Array[Array[Char]], visited: Array[Array[Boolean]], word: String, row: Int, column: Int, index: Int): Boolean = {
    if (row < 0 || row >= board.length || column < 0 || column >= board(0).length) {
      return false
    }
    if (visited(row)(column) || board(row)(column) != word(index)) {
      return false
    }
    if (index + 1 == word.length) {
      return true
    }
    visited(row)(column) = true
    val found: Boolean = search(board, visited, word, row + 1, column, index + 1) || search(board, visited, word, row - 1, column, index + 1) || search(board, visited, word, row, column + 1, index + 1) || search(board, visited, word, row, column - 1, index + 1)
    visited(row)(column) = false
    return found
  }
}
