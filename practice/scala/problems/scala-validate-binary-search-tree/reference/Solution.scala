class Solution {
  def isValidBST(root: TreeNode): Boolean = {
    return withinBounds(root, -2147483649L, 2147483648L)
  }

  private def withinBounds(root: TreeNode, lower: Long, upper: Long): Boolean = {
    if (root == null) {
      return true
    }
    val value: Long = root.`val`.toLong
    return lower < value && value < upper && withinBounds(root.left, lower, value) && withinBounds(root.right, value, upper)
  }
}
