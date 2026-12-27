class Solution {
  def searchMatrix(matrix: Array[Array[Int]], target: Int): Boolean = {
    if (matrix.length == 0 || matrix(0).length == 0) {
      return false
    }
    val columns: Int = matrix(0).length
    var low: Int = 0
    var high: Int = matrix.length * columns - 1
    while (low <= high) {
      val mid: Int = low + (high - low) / 2
      val value: Int = matrix(mid / columns)(mid % columns)
      if (value == target) {
        return true
      }
      if (value < target) {
        low = mid + 1
      } else {
        high = mid - 1
      }
    }
    return false
  }
}
