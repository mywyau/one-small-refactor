class Solution {
  def romanToInt(s: String): Int = {
    var total: Int = 0
    var nextValue: Int = 0
    locally {
      var index = s.length - 1
      while (index > -1) {
        val value: Int = romanValue(s(index))
        if (value < nextValue) {
          total -= value
        } else {
          total += value
        }
        nextValue = value
        index -= 1
      }
    }
    return total
  }

  private def romanValue(symbol: Char): Int = {
    if (symbol == 'I') {
      return 1
    }
    if (symbol == 'V') {
      return 5
    }
    if (symbol == 'X') {
      return 10
    }
    if (symbol == 'L') {
      return 50
    }
    if (symbol == 'C') {
      return 100
    }
    if (symbol == 'D') {
      return 500
    }
    return 1000
  }
}
