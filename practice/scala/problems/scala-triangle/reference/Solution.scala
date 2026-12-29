class Solution {
  def minimumTotal(triangle: java.util.List[java.util.List[java.lang.Integer]]): Int = {
    val rows: Int = triangle.size()
    val costs: Array[Int] = Array.ofDim[Int](rows)
    locally {
      var col = 0
      while (col < rows) {
        costs(col) = triangle.get(rows - 1).get(col)
        col += 1
      }
    }
    locally {
      var row = rows - 2
      while (row > -1) {
        locally {
          var col = 0
          while (col < row + 1) {
            costs(col) = triangle.get(row).get(col) + math.min(costs(col), costs(col + 1))
            col += 1
          }
        }
        row -= 1
      }
    }
    return costs(0)
  }
}
