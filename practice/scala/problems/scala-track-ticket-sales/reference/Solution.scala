import scala.jdk.CollectionConverters.*

class Solution {
  def trackSales(size: Int, operations: Array[Array[Int]]): Array[Int] = {
    val tree: Array[Long] = Array.ofDim[Long](size + 1)
    val answers: java.util.List[java.lang.Integer] = new java.util.ArrayList[java.lang.Integer]()
    for (operation <- operations) {
      if (operation(0) == 0) {
        var index: Int = operation(1) + 1
        while (index <= size) {
          tree(index) += operation(2).toLong
          index += index & -index
        }
      } else {
        val total: Long = sumBefore(tree, operation(2) + 1) - sumBefore(tree, operation(1))
        answers.add(total.toInt)
      }
    }
    return answers.asScala.iterator.map(_.intValue()).toArray
  }

  private def sumBefore(tree: Array[Long], end: Int): Long = {
    var index: Int = end
    var sumValue: Long = 0
    while (index > 0) {
      sumValue += tree(index)
      index -= index & -index
    }
    return sumValue
  }
}
