class Solution {
  def maximalSquare(matrix: Array[Array[Char]]): Int = {
    var best: Int = 0
    val sizes: Array[Int] = Array.ofDim[Int](matrix(0).length + 1)
    for (row <- matrix) {
      var diagonal: Int = 0
      locally {
        var col = 1
        while (col < sizes.length) {
          val above: Int = sizes(col)
          if (row(col - 1) == '1') {
            sizes(col) = 1 + math.min(diagonal, math.min(above, sizes(col - 1)))
          } else {
            sizes(col) = 0
          }
          best = math.max(best, sizes(col))
          diagonal = above
          col += 1
        }
      }
    }
    return best * best
  }
}
