class Solution {
  def isHappy(n: Int): Boolean = {
    var slow: Int = n
    var fast: Int = digitSquareSum(n)
    while (slow != fast) {
      slow = digitSquareSum(slow)
      fast = digitSquareSum(digitSquareSum(fast))
    }
    return slow == 1
  }

  private def digitSquareSum(n: Int): Int = {
    var remaining: Int = n
    var total: Int = 0
    while (remaining > 0) {
      val digit: Int = remaining % 10
      total += digit * digit
      remaining = remaining / 10
    }
    return total
  }
}
