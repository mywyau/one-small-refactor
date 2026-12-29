class Solution {
  def lowestCommonAncestor(root: TreeNode, p: TreeNode, q: TreeNode): TreeNode = {
    if (root == null || root == p || root == q) {
      return root
    }
    val left: TreeNode = lowestCommonAncestor(root.left, p, q)
    val right: TreeNode = lowestCommonAncestor(root.right, p, q)
    if (left != null && right != null) {
      return root
    }
    if (left != null) {
      return left
    }
    return right
  }
}
