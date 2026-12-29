class Solution {
  def hasPathSum(root: TreeNode, targetSum: Int): Boolean = {
    if (root == null) {
      return false
    }
    val remaining: Int = targetSum - root.`val`
    if (root.left == null && root.right == null) {
      return remaining == 0
    }
    return hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining)
  }
}
