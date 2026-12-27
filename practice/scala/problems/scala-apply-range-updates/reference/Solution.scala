class Solution {
  def applyUpdates(size: Int, updates: Array[Array[Int]]): Array[Int] = {
    val difference: Array[Int] = Array.ofDim[Int](size)
    for (update <- updates) {
      val first: Int = update(0)
      val last: Int = update(1)
      val change: Int = update(2)
      difference(first) += change
      if (last + 1 < size) {
        difference(last + 1) -= change
      }
    }
    locally {
      var index = 1
      while (index < size) {
        difference(index) += difference(index - 1)
        index += 1
      }
    }
    return difference
  }
}
