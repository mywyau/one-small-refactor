class Solution {
  def maxAreaOfIsland(grid: Array[Array[Int]]): Int = {
    if (grid.length == 0 || grid(0).length == 0) {
      return 0
    }
    val visited: Array[Array[Boolean]] = Array.ofDim[Boolean](grid.length, grid(0).length)
    val rows: Array[Int] = Array.ofDim[Int](grid.length * grid(0).length)
    val columns: Array[Int] = Array.ofDim[Int](rows.length)
    val directions: Array[Int] = Array(1, 0, -1, 0, 1)
    var largest: Int = 0
    locally {
      var row = 0
      while (row < grid.length) {
        locally {
          var column = 0
          while (column < grid(0).length) {
            if (grid(row)(column) == 1 && !visited(row)(column)) {
              largest = math.max(largest, area(grid, visited, rows, columns, directions, row, column))
            }
            column += 1
          }
        }
        row += 1
      }
    }
    return largest
  }

  private def area(grid: Array[Array[Int]], visited: Array[Array[Boolean]], rows: Array[Int], columns: Array[Int], directions: Array[Int], startRow: Int, startColumn: Int): Int = {
    visited(startRow)(startColumn) = true
    rows(0) = startRow
    columns(0) = startColumn
    var read: Int = 0
    var count: Int = 1
    while (read < count) {
      val row: Int = rows(read)
      val column: Int = columns(read)
      read += 1
      locally {
        var direction = 0
        while (direction < 4) {
          val nextRow: Int = row + directions(direction)
          val nextColumn: Int = column + directions(direction + 1)
          if (nextRow >= 0 && nextRow < grid.length && nextColumn >= 0 && nextColumn < grid(0).length) {
            if (grid(nextRow)(nextColumn) == 1 && !visited(nextRow)(nextColumn)) {
              visited(nextRow)(nextColumn) = true
              rows(count) = nextRow
              columns(count) = nextColumn
              count += 1
            }
          }
          direction += 1
        }
      }
    }
    return count
  }
}
