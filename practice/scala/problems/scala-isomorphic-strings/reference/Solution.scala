class Solution {
  def isIsomorphic(s: String, t: String): Boolean = {
    if (s.length != t.length) {
      return false
    }
    val left: Array[Int] = Array.ofDim[Int](128)
    val right: Array[Int] = Array.ofDim[Int](128)
    locally {
      var index = 0
      while (index < s.length) {
        val first: Int = s(index).toInt
        val second: Int = t(index).toInt
        if (left(first) != right(second)) {
          return false
        }
        left(first) = index + 1
        right(second) = index + 1
        index += 1
      }
    }
    return true
  }
}
