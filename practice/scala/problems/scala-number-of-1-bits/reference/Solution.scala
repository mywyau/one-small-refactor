class Solution {
  def hammingWeight(n: Int): Int = {
    var bits: Int = n
    var count: Int = 0
    while (bits != 0) {
      bits &= bits - 1
      count += 1
    }
    return count
  }
}
