class Solution {
  def sumNumbers(root: TreeNode): Int = {
    return sumPaths(root, 0)
  }

  private def sumPaths(root: TreeNode, prefixValue: Int): Int = {
    if (root == null) {
      return 0
    }
    val value: Int = 10 * prefixValue + root.`val`
    if (root.left == null && root.right == null) {
      return value
    }
    return sumPaths(root.left, value) + sumPaths(root.right, value)
  }
}
