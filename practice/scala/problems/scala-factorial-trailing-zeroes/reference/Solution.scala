class Solution {
  def trailingZeroes(n: Int): Int = {
    var remaining: Int = n
    var zeros: Int = 0
    while (remaining >= 5) {
      remaining = remaining / 5
      zeros += remaining
    }
    return zeros
  }
}
