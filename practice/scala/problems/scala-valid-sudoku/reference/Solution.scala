class Solution {
  def isValidSudoku(board: Array[Array[Char]]): Boolean = {
    val rows = Array.fill(9)(0)
    val columns = Array.fill(9)(0)
    val boxes = Array.fill(9)(0)
    var row = 0
    while (row < 9) {
      var column = 0
      while (column < 9) {
        val digit = board(row)(column)
        if (digit != '.') {
          val bit = 1 << (digit - '1')
          val box = (row / 3) * 3 + column / 3
          if (((rows(row) | columns(column) | boxes(box)) & bit) != 0) {
            return false
          }
          rows(row) |= bit
          columns(column) |= bit
          boxes(box) |= bit
        }
        column += 1
      }
      row += 1
    }
    true
  }
}
