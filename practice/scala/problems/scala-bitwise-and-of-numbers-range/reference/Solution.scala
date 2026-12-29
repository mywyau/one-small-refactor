class Solution {
  def rangeBitwiseAnd(left: Int, right: Int): Int = {
    var low: Int = left
    var high: Int = right
    var shifted: Int = 0
    while (low != high) {
      low = low >> 1
      high = high >> 1
      shifted += 1
    }
    return low << shifted
  }
}
