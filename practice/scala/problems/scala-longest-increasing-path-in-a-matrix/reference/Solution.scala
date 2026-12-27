class Solution {
  def longestIncreasingPath(matrix: Array[Array[Int]]): Int = {
    if (matrix.length == 0 || matrix(0).length == 0) {
      return 0
    }
    val lengths: Array[Array[Int]] = Array.ofDim[Int](matrix.length, matrix(0).length)
    var best: Int = 0
    val directions: Array[Int] = Array(1, 0, -1, 0, 1)
    locally {
      var row = 0
      while (row < matrix.length) {
        locally {
          var column = 0
          while (column < matrix(0).length) {
            best = math.max(best, visit(matrix, lengths, directions, row, column))
            column += 1
          }
        }
        row += 1
      }
    }
    return best
  }

  private def visit(matrix: Array[Array[Int]], lengths: Array[Array[Int]], directions: Array[Int], row: Int, column: Int): Int = {
    if (lengths(row)(column) > 0) {
      return lengths(row)(column)
    }
    var best: Int = 1
    locally {
      var direction = 0
      while (direction < 4) {
        val r: Int = row + directions(direction)
        val c: Int = column + directions(direction + 1)
        if (r >= 0 && r < matrix.length && c >= 0 && c < matrix(0).length && matrix(r)(c) > matrix(row)(column)) {
          best = math.max(best, 1 + visit(matrix, lengths, directions, r, c))
        }
        direction += 1
      }
    }
    lengths(row)(column) = best
    return best
  }
}
