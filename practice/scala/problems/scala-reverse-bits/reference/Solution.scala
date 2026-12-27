class Solution {
  def reverseBits(n: Int): Int = {
    var bits: Int = n
    var reversed: Int = 0
    locally {
      var index = 0
      while (index < 32) {
        reversed = reversed << 1 | bits & 1
        bits = (bits >>> 1)
        index += 1
      }
    }
    return reversed
  }
}
