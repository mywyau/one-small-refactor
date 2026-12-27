class Solution {
  def isMatch(s: String, p: String): Boolean = {
    val matches: Array[Array[Boolean]] = Array.ofDim[Boolean](s.length + 1, p.length + 1)
    matches(0)(0) = true
    locally {
      var column = 2
      while (column < p.length + 1) {
        if (p(column - 1) == '*') {
          matches(0)(column) = matches(0)(column - 2)
        }
        column += 1
      }
    }
    locally {
      var row = 1
      while (row < s.length + 1) {
        val current: Char = s(row - 1)
        locally {
          var column = 1
          while (column < p.length + 1) {
            val token: Char = p(column - 1)
            if (token == '*' && column >= 2) {
              val previous: Char = p(column - 2)
              matches(row)(column) = matches(row)(column - 2) || (previous == '.' || previous == current) && matches(row - 1)(column)
            } else if (token == '.' || token == current) {
              matches(row)(column) = matches(row - 1)(column - 1)
            }
            column += 1
          }
        }
        row += 1
      }
    }
    return matches(s.length)(p.length)
  }
}
