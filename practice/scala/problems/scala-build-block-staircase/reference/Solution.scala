class Solution {
  def completeRows(blocks: Int): Int = {
    var remaining = blocks
    var rows = 0
    var nextRow = 1
    while (remaining >= nextRow) {
      remaining -= nextRow
      rows += 1
      nextRow += 1
    }
    rows
  }
}
