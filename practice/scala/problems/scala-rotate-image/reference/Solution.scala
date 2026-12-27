class Solution {
  def rotate(matrix: Array[Array[Int]]): Unit = {
    val size: Int = matrix.length
    locally {
      var row = 0
      while (row < size) {
        locally {
          var column = row + 1
          while (column < size) {
            val saved: Int = matrix(row)(column)
            matrix(row)(column) = matrix(column)(row)
            matrix(column)(row) = saved
            column += 1
          }
        }
        row += 1
      }
    }
    for (row <- matrix) {
      locally {
        var left = 0
        while (left < size / 2) {
          val right: Int = size - 1 - left
          val saved: Int = row(left)
          row(left) = row(right)
          row(right) = saved
          left += 1
        }
      }
    }
  }
}
