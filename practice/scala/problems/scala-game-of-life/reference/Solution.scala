class Solution {
  def gameOfLife(board: Array[Array[Int]]): Unit = {
    locally {
      var row = 0
      while (row < board.length) {
        locally {
          var col = 0
          while (col < board(row).length) {
            var neighbours: Int = 0
            locally {
              var dr = -1
              while (dr < 2) {
                locally {
                  var dc = -1
                  while (dc < 2) {
                    val r: Int = row + dr
                    val c: Int = col + dc
                    if ((dr != 0 || dc != 0) && r >= 0 && r < board.length && c >= 0 && c < board(r).length) {
                      neighbours += board(r)(c) & 1
                    }
                    dc += 1
                  }
                }
                dr += 1
              }
            }
            if (neighbours == 3 || neighbours == 2 && board(row)(col) == 1) {
              board(row)(col) |= 2
            }
            col += 1
          }
        }
        row += 1
      }
    }
    for (row <- board) {
      locally {
        var col = 0
        while (col < row.length) {
          row(col) >>= 1
          col += 1
        }
      }
    }
  }
}
