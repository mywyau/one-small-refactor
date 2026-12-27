class Solution {
  def wallsAndGates(rooms: Array[Array[Int]]): Unit = {
    if (rooms.length == 0 || rooms(0).length == 0) {
      return
    }
    val rows: Int = rooms.length
    val columns: Int = rooms(0).length
    val queue: Array[Int] = Array.ofDim[Int](rows * columns)
    var read: Int = 0
    var next: Int = 0
    locally {
      var row = 0
      while (row < rows) {
        locally {
          var column = 0
          while (column < columns) {
            if (rooms(row)(column) == 0) {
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
      read += 1
      locally {
        var direction = 0
        while (direction < 4) {
          val r: Int = row + directions(direction)
          val c: Int = column + directions(direction + 1)
          if (r >= 0 && r < rows && c >= 0 && c < columns && rooms(r)(c) == 2147483647) {
            rooms(r)(c) = rooms(row)(column) + 1
            queue(next) = r * columns + c
            next += 1
          }
          direction += 1
        }
      }
    }
  }
}
