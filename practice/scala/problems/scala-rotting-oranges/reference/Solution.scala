class Solution {
  def orangesRotting(grid: Array[Array[Int]]): Int = {
    if (grid.length == 0 || grid(0).length == 0) {
      return 0
    }
    val rows: Int = grid.length
    val columns: Int = grid(0).length
    val queue: Array[Int] = Array.ofDim[Int](rows * columns)
    val distances: Array[Int] = Array.ofDim[Int](queue.length)
    var read: Int = 0
    var next: Int = 0
    var fresh: Int = 0
    var minutes: Int = 0
    locally {
      var row = 0
      while (row < rows) {
        locally {
          var column = 0
          while (column < columns) {
            if (grid(row)(column) == 1) {
              fresh += 1
            } else if (grid(row)(column) == 2) {
              queue(next) = row * columns + column
              next += 1
            }
            column += 1
          }
        }
        row += 1
      }
    }
    val directions: Array[Int] = Array(1, 0, -1, 0, 1)
    while (read < next) {
      val row: Int = queue(read) / columns
      val column: Int = queue(read) % columns
      val distance: Int = distances(read)
      read += 1
      locally {
        var direction = 0
        while (direction < 4) {
          val r: Int = row + directions(direction)
          val c: Int = column + directions(direction + 1)
          if (r >= 0 && r < rows && c >= 0 && c < columns && grid(r)(c) == 1) {
            grid(r)(c) = 2
            fresh -= 1
            queue(next) = r * columns + c
            distances(next) = distance + 1
            minutes = distance + 1
            next += 1
          }
          direction += 1
        }
      }
    }
    if (fresh > 0) {
      return -1
    }
    return minutes
  }
}
