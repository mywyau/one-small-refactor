class Solution {
  def spiralOrder(matrix: Array[Array[Int]]): java.util.List[java.lang.Integer] = {
    val result: java.util.List[java.lang.Integer] = new java.util.ArrayList[java.lang.Integer]()
    if (matrix.length == 0) {
      return result
    }
    var top: Int = 0
    var bottom: Int = matrix.length - 1
    var left: Int = 0
    var right: Int = matrix(0).length - 1
    while (left <= right && top <= bottom) {
      locally {
        var column = left
        while (column < right + 1) {
          result.add(matrix(top)(column))
          column += 1
        }
      }
      top += 1
      locally {
        var row = top
        while (row < bottom + 1) {
          result.add(matrix(row)(right))
          row += 1
        }
      }
      right -= 1
      if (top <= bottom) {
        locally {
          var column = right
          while (column > left - 1) {
            result.add(matrix(bottom)(column))
            column -= 1
          }
        }
        bottom -= 1
      }
      if (left <= right) {
        locally {
          var row = bottom
          while (row > top - 1) {
            result.add(matrix(row)(left))
            row -= 1
          }
        }
        left += 1
      }
    }
    return result
  }
}
