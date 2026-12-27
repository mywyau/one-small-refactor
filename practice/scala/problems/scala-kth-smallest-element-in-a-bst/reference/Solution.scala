class Solution {
  def kthSmallest(root: TreeNode, k: Int): Int = {
    val remaining: Array[Int] = Array(k)
    val result: TreeNode = selectNode(root, remaining)
    if (result == null) {
      return 0
    }
    return result.`val`
  }

  private def selectNode(root: TreeNode, remaining: Array[Int]): TreeNode = {
    if (root == null) {
      return null
    }
    val left: TreeNode = selectNode(root.left, remaining)
    if (left != null) {
      return left
    }
    remaining(0) -= 1
    if (remaining(0) == 0) {
      return root
    }
    return selectNode(root.right, remaining)
  }
}
