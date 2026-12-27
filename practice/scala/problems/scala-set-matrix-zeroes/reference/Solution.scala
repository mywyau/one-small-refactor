class Solution {
  def setZeroes(matrix: Array[Array[Int]]): Unit = {
    if (matrix.length == 0 || matrix(0).length == 0) {
      return
    }
    var firstColumn: Boolean = false
    var firstRow: Boolean = false
    for (row <- matrix) {
      firstColumn = firstColumn || row(0) == 0
    }
    for (value <- matrix(0)) {
      firstRow = firstRow || value == 0
    }
    locally {
      var row = 1
      while (row < matrix.length) {
        locally {
          var column = 1
          while (column < matrix(0).length) {
            if (matrix(row)(column) == 0) {
              matrix(row)(0) = 0
              matrix(0)(column) = 0
            }
            column += 1
          }
        }
        row += 1
      }
    }
    locally {
      var row = 1
      while (row < matrix.length) {
        locally {
          var column = 1
          while (column < matrix(0).length) {
            if (matrix(row)(0) == 0 || matrix(0)(column) == 0) {
              matrix(row)(column) = 0
            }
            column += 1
          }
        }
        row += 1
      }
    }
    if (firstColumn) {
      for (row <- matrix) {
        row(0) = 0
      }
    }
    if (firstRow) {
      locally {
        var column = 0
        while (column < matrix(0).length) {
          matrix(0)(column) = 0
          column += 1
        }
      }
    }
  }
}
