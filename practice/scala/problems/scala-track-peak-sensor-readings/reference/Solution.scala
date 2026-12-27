import scala.jdk.CollectionConverters.*

class Solution {
  def rangePeaks(readings: Array[Int], operations: Array[Array[Int]]): Array[Int] = {
    val size: Int = readings.length
    val tree: Array[Int] = Array.ofDim[Int](2 * size)
    locally {
      var index = 0
      while (index < size) {
        tree(size + index) = readings(index)
        index += 1
      }
    }
    locally {
      var index = size - 1
      while (index > 0) {
        tree(index) = math.max(tree(2 * index), tree(2 * index + 1))
        index -= 1
      }
    }
    val answers: java.util.List[java.lang.Integer] = new java.util.ArrayList[java.lang.Integer]()
    for (operation <- operations) {
      if (operation(0) == 0) {
        var index: Int = size + operation(1)
        tree(index) = operation(2)
        index = index / 2
        while (index > 0) {
          tree(index) = math.max(tree(2 * index), tree(2 * index + 1))
          index = index / 2
        }
      } else {
        var left: Int = size + operation(1)
        var right: Int = size + operation(2) + 1
        var peak: Int = -1000001
        while (left < right) {
          if (left % 2 == 1) {
            peak = math.max(peak, tree(left))
            left += 1
          }
          if (right % 2 == 1) {
            right -= 1
            peak = math.max(peak, tree(right))
          }
          left = left / 2
          right = right / 2
        }
        answers.add(peak)
      }
    }
    return answers.asScala.iterator.map(_.intValue()).toArray
  }
}
