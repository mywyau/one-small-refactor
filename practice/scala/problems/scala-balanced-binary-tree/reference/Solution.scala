class Solution {
  def isBalanced(root: TreeNode): Boolean = {
    return height(root) >= 0
  }

  private def height(root: TreeNode): Int = {
    if (root == null) {
      return 0
    }
    val left: Int = height(root.left)
    if (left < 0) {
      return -1
    }
    val right: Int = height(root.right)
    if (right < 0 || math.abs(left - right) > 1) {
      return -1
    }
    return 1 + math.max(left, right)
  }
}
