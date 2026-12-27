class Solution {
  def solve(board: Array[Array[Char]]): Unit = {
    if (board.length == 0 || board(0).length == 0) {
      return
    }
    val rows: Int = board.length
    val columns: Int = board(0).length
    val queue: Array[Int] = Array.ofDim[Int](rows * columns)
    var read: Int = 0
    var next: Int = 0
    locally {
      var r = 0
      while (r < rows) {
        locally {
          var c = 0
          while (c < columns) {
            if ((r == 0 || r == rows - 1 || c == 0 || c == columns - 1) && board(r)(c) == 'O') {
              board(r)(c) = '#'
              queue(next) = r * columns + c
              next += 1
            }
            c += 1
          }
        }
        r += 1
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
          if (r >= 0 && r < rows && c >= 0 && c < columns && board(r)(c) == 'O') {
            board(r)(c) = '#'
            queue(next) = r * columns + c
            next += 1
          }
          direction += 1
        }
      }
    }
    locally {
      var r = 0
      while (r < rows) {
        locally {
          var c = 0
          while (c < columns) {
            if (board(r)(c) == 'O') {
              board(r)(c) = 'X'
            } else if (board(r)(c) == '#') {
              board(r)(c) = 'O'
            }
            c += 1
          }
        }
        r += 1
      }
    }
  }
}
