class Solution {
  def countDistinctNeighbours(limit: Int): Int = {
    val digits: String = limit.toString
    val memo: Array[Array[Int]] = Array.ofDim[Int](digits.length, 11)
    locally {
      var index = 0
      while (index < digits.length) {
        locally {
          var previous = 0
          while (previous < 11) {
            memo(index)(previous) = -1
            previous += 1
          }
        }
        index += 1
      }
    }
    return countWays(digits, 0, 10, true, memo)
  }

  private def countWays(digits: String, index: Int, previous: Int, tight: Boolean, memo: Array[Array[Int]]): Int = {
    if (index == digits.length) {
      if (previous == 10) {
        return 0
      }
      return 1
    }
    if (!tight && memo(index)(previous) != -1) {
      return memo(index)(previous)
    }
    val limitDigit: Int = digits(index).toInt - '0'.toInt
    var top: Int = 9
    if (tight) {
      top = limitDigit
    }
    var result: Int = 0
    locally {
      var digit = 0
      while (digit < top + 1) {
        if (digit != previous) {
          var nextPrevious: Int = digit
          if (previous == 10 && digit == 0) {
            nextPrevious = 10
          }
          result += countWays(digits, index + 1, nextPrevious, tight && digit == limitDigit, memo)
        }
        digit += 1
      }
    }
    if (!tight) {
      memo(index)(previous) = result
    }
    return result
  }
}
