class Solution {
  def lowestCommonAncestor(root: TreeNode, p: TreeNode, q: TreeNode): TreeNode = {
    if (p == null || q == null) {
      return null
    }
    val low: Int = math.min(p.`val`, q.`val`)
    val high: Int = math.max(p.`val`, q.`val`)
    var current: TreeNode = root
    while (current != null) {
      if (current.`val` < low) {
        current = current.right
      } else if (current.`val` > high) {
        current = current.left
      } else {
        return current
      }
    }
    return null
  }
}
