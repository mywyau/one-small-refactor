class Solution {
  def numDistinct(s: String, t: String): Int = {
    val ways: Array[Int] = Array.ofDim[Int](t.length + 1)
    ways(0) = 1
    locally {
      var source = 0
      while (source < s.length) {
        locally {
          var chosen = t.length
          while (chosen > 0) {
            if (s(source) == t(chosen - 1)) {
              ways(chosen) += ways(chosen - 1)
            }
            chosen -= 1
          }
        }
        source += 1
      }
    }
    return ways(t.length)
  }
}
