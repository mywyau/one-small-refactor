class Solution {
  def isSymmetric(root: TreeNode): Boolean = {
    return root == null || mirror(root.left, root.right)
  }

  private def mirror(left: TreeNode, right: TreeNode): Boolean = {
    if (left == null || right == null) {
      return left == right
    }
    return left.`val` == right.`val` && mirror(left.left, right.right) && mirror(left.right, right.left)
  }
}
