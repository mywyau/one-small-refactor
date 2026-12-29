class Solution {
  def isPalindrome(x: Int): Boolean = {
    if (x < 0 || x != 0 && x % 10 == 0) {
      return false
    }
    var remaining: Int = x
    var reversedHalf: Int = 0
    while (remaining > reversedHalf) {
      reversedHalf = reversedHalf * 10 + remaining % 10
      remaining = remaining / 10
    }
    return remaining == reversedHalf || remaining == reversedHalf / 10
  }
}
