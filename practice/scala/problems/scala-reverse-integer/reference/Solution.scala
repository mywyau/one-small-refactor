class Solution {
  def reverse(x: Int): Int = {
    var remaining: Int = x
    var result: Int = 0
    while (remaining != 0) {
      val digit: Int = remaining % 10
      remaining = remaining / 10
      if (result > 214748364 || result == 214748364 && digit > 7) {
        return 0
      }
      if (result < -214748364 || result == -214748364 && digit < -8) {
        return 0
      }
      result = result * 10 + digit
    }
    return result
  }
}
