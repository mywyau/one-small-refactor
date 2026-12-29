class Solution {
  def totalNQueens(n: Int): Int = {
    return countPlacements((1 << n) - 1, 0, 0, 0)
  }

  private def countPlacements(full: Int, used: Int, down: Int, up: Int): Int = {
    if (used == full) {
      return 1
    }
    var available: Int = full & ~(used | down | up)
    var result: Int = 0
    while (available != 0) {
      val chosen: Int = available & -available
      available ^= chosen
      result += countPlacements(full, used | chosen, (down | chosen) << 1, (up | chosen) >> 1)
    }
    return result
  }
}
