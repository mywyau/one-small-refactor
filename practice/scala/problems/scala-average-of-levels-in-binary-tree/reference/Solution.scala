class Solution {
  def averageOfLevels(root: TreeNode): java.util.List[java.lang.Double] = {
    val result: java.util.List[java.lang.Double] = new java.util.ArrayList[java.lang.Double]()
    val queue: java.util.List[TreeNode] = new java.util.ArrayList[TreeNode]()
    if (root != null) {
      queue.add(root)
    }
    var read: Int = 0
    while (read < queue.size()) {
      val end: Int = queue.size()
      val width: Int = end - read
      var sumValue: Double = 0.0
      while (read < end) {
        val nodeValue: TreeNode = queue.get(read)
        read += 1
        if (nodeValue != null) {
          sumValue += nodeValue.`val`.toDouble
          if (nodeValue.left != null) {
            queue.add(nodeValue.left)
          }
          if (nodeValue.right != null) {
            queue.add(nodeValue.right)
          }
        }
      }
      result.add(sumValue / width.toDouble)
    }
    return result
  }
}
