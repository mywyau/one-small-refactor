class Solution {
  def countBits(n: Int): Array[Int] = {
    val counts: Array[Int] = Array.ofDim[Int](n + 1)
    locally {
      var value = 1
      while (value < n + 1) {
        counts(value) = counts(value / 2) + value % 2
        value += 1
      }
    }
    return counts
  }
}
