class Solution {
  def pacificAtlantic(heights: Array[Array[Int]]): java.util.List[java.util.List[java.lang.Integer]] = {
    val result: java.util.List[java.util.List[java.lang.Integer]] = new java.util.ArrayList[java.util.List[java.lang.Integer]]()
    if (heights.length == 0 || heights(0).length == 0) {
      return result
    }
    val pacific: Array[Array[Boolean]] = reachable(heights, false)
    val atlantic: Array[Array[Boolean]] = reachable(heights, true)
    locally {
      var row = 0
      while (row < heights.length) {
        locally {
          var column = 0
          while (column < heights(0).length) {
            if (pacific(row)(column) && atlantic(row)(column)) {
              val point: java.util.List[java.lang.Integer] = new java.util.ArrayList[java.lang.Integer]()
              point.add(row)
              point.add(column)
              result.add(point)
            }
            column += 1
          }
        }
        row += 1
      }
    }
    return result
  }

  private def reachable(heights: Array[Array[Int]], fromBottomRight: Boolean): Array[Array[Boolean]] = {
    val rowCount: Int = heights.length
    val columnCount: Int = heights(0).length
    val reached: Array[Array[Boolean]] = Array.ofDim[Boolean](rowCount, columnCount)
    val queue: Array[Int] = Array.ofDim[Int](rowCount * columnCount)
    var read: Int = 0
    var next: Int = 0
    locally {
      var row = 0
      while (row < rowCount) {
        var border: Int = 0
        if (fromBottomRight) {
          border = columnCount - 1
        }
        queue(next) = row * columnCount + border
        reached(row)(border) = true
        next += 1
        row += 1
      }
    }
    locally {
      var column = 0
      while (column < columnCount) {
        var border: Int = 0
        if (fromBottomRight) {
          border = rowCount - 1
        }
        if (!reached(border)(column)) {
          reached(border)(column) = true
          queue(next) = border * columnCount + column
          next += 1
        }
        column += 1
      }
    }
    val directions: Array[Int] = Array(1, 0, -1, 0, 1)
    while (read < next) {
      val row: Int = queue(read) / columnCount
      val column: Int = queue(read) % columnCount
      read += 1
      locally {
        var direction = 0
        while (direction < 4) {
          val r: Int = row + directions(direction)
          val c: Int = column + directions(direction + 1)
          if (r >= 0 && r < rowCount && c >= 0 && c < columnCount) {
            if (!reached(r)(c) && heights(r)(c) >= heights(row)(column)) {
              reached(r)(c) = true
              queue(next) = r * columnCount + c
              next += 1
            }
          }
          direction += 1
        }
      }
    }
    return reached
  }
}
