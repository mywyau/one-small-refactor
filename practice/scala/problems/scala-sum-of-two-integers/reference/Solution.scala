class Solution {
  def getSum(a: Int, b: Int): Int = {
    var sumValue: Int = a
    var carry: Int = b
    while (carry != 0) {
      val carryBits: Int = (sumValue & carry) << 1
      sumValue ^= carry
      carry = carryBits
    }
    return sumValue
  }
}
