class Solution {
  def goodNodes(root: TreeNode): Int = {
    if (root == null) {
      return 0
    }
    return countGood(root, root.`val`)
  }

  private def countGood(root: TreeNode, highest: Int): Int = {
    if (root == null) {
      return 0
    }
    var count: Int = 0
    if (root.`val` >= highest) {
      count = 1
    }
    val nextHighest: Int = math.max(highest, root.`val`)
    return count + countGood(root.left, nextHighest) + countGood(root.right, nextHighest)
  }
}
