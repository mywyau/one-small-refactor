class Solution {
  def findRedundantConnection(edges: Array[Array[Int]]): Array[Int] = {
    val parents: Array[Int] = Array.ofDim[Int](edges.length + 1)
    val sizes: Array[Int] = Array.ofDim[Int](parents.length)
    locally {
      var nodeIndex = 0
      while (nodeIndex < parents.length) {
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
          return edge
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
    return Array.empty[Int]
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
