class Solution {
  def countNodes(root: TreeNode): Int = {
    if (root == null) {
      return 0
    }
    var left: TreeNode = root
    var right: TreeNode = root
    var leftDepth: Int = 0
    var rightDepth: Int = 0
    while (left != null) {
      leftDepth += 1
      left = left.left
    }
    while (right != null) {
      rightDepth += 1
      right = right.right
    }
    if (leftDepth == rightDepth) {
      return (1 << leftDepth) - 1
    }
    return 1 + countNodes(root.left) + countNodes(root.right)
  }
}
