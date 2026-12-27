class Solution {
  def myPow(x: Double, n: Int): Double = {
    var factor: Double = x
    var exponent: Long = n.toLong
    if (exponent < 0) {
      factor = 1.0 / factor
      exponent = -exponent
    }
    var result: Double = 1.0
    while (exponent > 0) {
      if (exponent % 2 == 1) {
        result *= factor
      }
      exponent = exponent / 2
      factor *= factor
    }
    return result
  }
}
