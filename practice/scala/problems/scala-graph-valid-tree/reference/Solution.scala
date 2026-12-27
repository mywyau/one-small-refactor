class Solution {
  def validTree(n: Int, edges: Array[Array[Int]]): Boolean = {
    if (edges.length != n - 1) {
      return false
    }
    val parents: Array[Int] = Array.ofDim[Int](n)
    val sizes: Array[Int] = Array.ofDim[Int](n)
    locally {
      var nodeIndex = 0
      while (nodeIndex < n) {
        parents(nodeIndex) = nodeIndex
        sizes(nodeIndex) = 1
        nodeIndex += 1
      }
    }
    locally {
      val iterator = edges.iterator
      while (iterator.hasNext) {
        val edge = iterator.next()
        val left: Int = find(parents, edge(0))
        val right: Int = find(parents, edge(1))
        if (left == right) {
          return false
        }
        if (sizes(left) < sizes(right)) {
          parents(left) = right
          sizes(right) += sizes(left)
        } else {
          parents(right) = left
          sizes(left) += sizes(right)
        }
      }
    }
    return true
  }

  private def find(parents: Array[Int], nodeIndex: Int): Int = {
    var root: Int = nodeIndex
    while (parents(root) != root) {
      parents(root) = parents(parents(root))
      root = parents(root)
    }
    return root
  }
}
