class Solution {
  def swimInWater(grid: Array[Array[Int]]): Int = {
    val last: Int = grid.length - 1
    var low: Int = math.max(grid(0)(0), grid(last)(last))
    var high: Int = low
    for (row <- grid) {
      for (height <- row) {
        high = math.max(high, height)
      }
    }
    while (low < high) {
      val level: Int = low + (high - low) / 2
      if (canReach(grid, level)) {
        high = level
      } else {
        low = level + 1
      }
    }
    return low
  }

  private def canReach(grid: Array[Array[Int]], level: Int): Boolean = {
    val size: Int = grid.length
    val visited: Array[Array[Boolean]] = Array.ofDim[Boolean](size, size)
    visited(0)(0) = true
    val queue: Array[Int] = Array.ofDim[Int](size * size)
    val directions: Array[Int] = Array(1, 0, -1, 0, 1)
    var read: Int = 0
    var next: Int = 1
    while (read < next) {
      val row: Int = queue(read) / size
      val column: Int = queue(read) % size
      read += 1
      if (row == size - 1 && column == size - 1) {
        return true
      }
      locally {
        var direction = 0
        while (direction < 4) {
          val r: Int = row + directions(direction)
          val c: Int = column + directions(direction + 1)
          if (r >= 0 && r < size && c >= 0 && c < size && !visited(r)(c) && grid(r)(c) <= level) {
            visited(r)(c) = true
            queue(next) = r * size + c
            next += 1
          }
          direction += 1
        }
      }
    }
    return false
  }
}
