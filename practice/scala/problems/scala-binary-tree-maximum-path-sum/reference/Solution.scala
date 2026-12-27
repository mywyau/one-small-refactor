class Solution {
  def maxPathSum(root: TreeNode): Int = {
    if (root == null) {
      return 0
    }
    val best: Array[Int] = Array(root.`val`)
    maxBranch(root, best)
    return best(0)
  }

  private def maxBranch(root: TreeNode, best: Array[Int]): Int = {
    if (root == null) {
      return 0
    }
    val left: Int = math.max(0, maxBranch(root.left, best))
    val right: Int = math.max(0, maxBranch(root.right, best))
    best(0) = math.max(best(0), left + root.`val` + right)
    return root.`val` + math.max(left, right)
  }
}
