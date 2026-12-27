class Solution {
  def diameterOfBinaryTree(root: TreeNode): Int = {
    val longest: Array[Int] = Array.ofDim[Int](1)
    height(root, longest)
    return longest(0)
  }

  private def height(root: TreeNode, longest: Array[Int]): Int = {
    if (root == null) {
      return 0
    }
    val left: Int = height(root.left, longest)
    val right: Int = height(root.right, longest)
    longest(0) = math.max(longest(0), left + right)
    return 1 + math.max(left, right)
  }
}
