class Solution {
  def uniquePathsWithObstacles(obstacleGrid: Array[Array[Int]]): Int = {
    val paths: Array[Int] = Array.ofDim[Int](obstacleGrid(0).length)
    paths(0) = 1
    for (row <- obstacleGrid) {
      locally {
        var col = 0
        while (col < row.length) {
          if (row(col) == 1) {
            paths(col) = 0
          } else if (col > 0) {
            paths(col) += paths(col - 1)
          }
          col += 1
        }
      }
    }
    return paths(paths.length - 1)
  }
}
