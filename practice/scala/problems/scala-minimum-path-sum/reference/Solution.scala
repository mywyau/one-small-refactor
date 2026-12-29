class Solution {
  def minPathSum(grid: Array[Array[Int]]): Int = {
    val costs: Array[Int] = Array.ofDim[Int](grid(0).length)
    costs(0) = grid(0)(0)
    locally {
      var col = 1
      while (col < costs.length) {
        costs(col) = costs(col - 1) + grid(0)(col)
        col += 1
      }
    }
    locally {
      var row = 1
      while (row < grid.length) {
        costs(0) += grid(row)(0)
        locally {
          var col = 1
          while (col < costs.length) {
            costs(col) = grid(row)(col) + math.min(costs(col), costs(col - 1))
            col += 1
          }
        }
        row += 1
      }
    }
    return costs(costs.length - 1)
  }
}
