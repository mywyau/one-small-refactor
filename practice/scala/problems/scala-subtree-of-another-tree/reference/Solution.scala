class Solution {
  def isSubtree(root: TreeNode, subRoot: TreeNode): Boolean = {
    if (subRoot == null) {
      return true
    }
    if (root == null) {
      return false
    }
    return sameTree(root, subRoot) || isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot)
  }

  private def sameTree(first: TreeNode, second: TreeNode): Boolean = {
    if (first == null || second == null) {
      return first == second
    }
    return first.`val` == second.`val` && sameTree(first.left, second.left) && sameTree(first.right, second.right)
  }
}
