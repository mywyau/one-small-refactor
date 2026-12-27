class Solution {
  def countArrangements(size: Int, blocked: Array[Array[Int]]): Int = {
    val blockedColumns: Array[Int] = Array.ofDim[Int](size)
    for (square <- blocked) {
      blockedColumns(square(0)) |= 1 << square(1)
    }
    return place(0, 0, 0, 0, (1 << size) - 1, blockedColumns)
  }

  private def place(row: Int, used: Int, descending: Int, ascending: Int, full: Int, blocked: Array[Int]): Int = {
    if (row == blocked.length) {
      return 1
    }
    var choices: Int = full & ~(used | descending | ascending | blocked(row))
    var total: Int = 0
    while (choices != 0) {
      val column: Int = choices & -choices
      choices ^= column
      total += place(row + 1, used | column, (descending | column) << 1, (ascending | column) >> 1, full, blocked)
    }
    return total
  }
}
