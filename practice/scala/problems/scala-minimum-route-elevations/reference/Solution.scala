class Solution {
  def rangeMinimums(elevations: Array[Int], ranges: Array[Array[Int]]): Array[Int] = {
    val size: Int = elevations.length
    if (size == 0) {
      return Array.empty[Int]
    }
    val logs: Array[Int] = Array.ofDim[Int](size + 1)
    locally {
      var length = 2
      while (length < logs.length) {
        logs(length) = 1 + logs(length / 2)
        length += 1
      }
    }
    val table: Array[Array[Int]] = Array.ofDim[Int](logs(size) + 1, size)
    table(0) = elevations.clone()
    locally {
      var level = 1
      while (level < table.length) {
        val half: Int = 1 << level - 1
        locally {
          var index = 0
          while (index < size - 2 * half + 1) {
            table(level)(index) = math.min(table(level - 1)(index), table(level - 1)(index + half))
            index += 1
          }
        }
        level += 1
      }
    }
    val result: Array[Int] = Array.ofDim[Int](ranges.length)
    locally {
      var index = 0
      while (index < ranges.length) {
        val left: Int = ranges(index)(0)
        val right: Int = ranges(index)(1)
        val level: Int = logs(right - left + 1)
        result(index) = math.min(table(level)(left), table(level)(right - (1 << level) + 1))
        index += 1
      }
    }
    return result
  }
}
