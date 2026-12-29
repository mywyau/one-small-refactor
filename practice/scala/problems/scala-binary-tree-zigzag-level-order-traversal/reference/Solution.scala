class Solution {
  def zigzagLevelOrder(root: TreeNode): java.util.List[java.util.List[java.lang.Integer]] = {
    val result: java.util.List[java.util.List[java.lang.Integer]] = new java.util.ArrayList[java.util.List[java.lang.Integer]]()
    val queue: java.util.List[TreeNode] = new java.util.ArrayList[TreeNode]()
    if (root != null) {
      queue.add(root)
    }
    var read: Int = 0
    var forward: Boolean = true
    while (read < queue.size()) {
      val end: Int = queue.size()
      val width: Int = end - read
      val values: Array[Int] = Array.ofDim[Int](width)
      locally {
        var index = 0
        while (index < width) {
          val current: TreeNode = queue.get(read)
          read += 1
          if (current != null) {
            if (forward) {
              values(index) = current.`val`
            } else {
              values(width - 1 - index) = current.`val`
            }
            if (current.left != null) {
              queue.add(current.left)
            }
            if (current.right != null) {
              queue.add(current.right)
            }
          }
          index += 1
        }
      }
      val level: java.util.List[java.lang.Integer] = new java.util.ArrayList[java.lang.Integer]()
      for (value <- values) {
        level.add(value)
      }
      result.add(level)
      forward = !forward
    }
    return result
  }
}
