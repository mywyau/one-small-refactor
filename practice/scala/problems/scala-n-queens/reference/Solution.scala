class Solution {
  def solveNQueens(n: Int): java.util.List[java.util.List[String]] = {
    val columns: Array[Int] = Array.ofDim[Int](n)
    return place(0, n, columns, 0, 0, 0, new java.util.ArrayList[java.util.List[String]]())
  }

  private def place(row: Int, size: Int, columns: Array[Int], used: Int, descending: Int, ascending: Int, resultInput: java.util.List[java.util.List[String]]): java.util.List[java.util.List[String]] = {
    var result: java.util.List[java.util.List[String]] = resultInput
    if (row == size) {
      val board: java.util.List[String] = new java.util.ArrayList[String]()
      for (queen <- columns) {
        val line: Array[Char] = Array.ofDim[Char](size)
        locally {
          var column = 0
          while (column < size) {
            line(column) = '.'
            column += 1
          }
        }
        line(queen) = 'Q'
        board.add(new String(line, 0, line.length - 0))
      }
      result.add(board)
      return result
    }
    var available: Int = (1 << size) - 1 & ~(used | descending | ascending)
    while (available != 0) {
      val bit: Int = available & -available
      available ^= bit
      var position: Int = 0
      while (1 << position != bit) {
        position += 1
      }
      columns(row) = position
      result = place(row + 1, size, columns, used | bit, (descending | bit) << 1, (ascending | bit) >> 1, result)
    }
    return result
  }
}
