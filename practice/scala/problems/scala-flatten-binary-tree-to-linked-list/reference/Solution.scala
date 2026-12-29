class Solution {
  def flatten(root: TreeNode): Unit = {
    var current: TreeNode = root
    while (current != null) {
      if (current.left != null) {
        var last: TreeNode = current.left
        while (last.right != null) {
          last = last.right
        }
        last.right = current.right
        current.right = current.left
        current.left = null
      }
      current = current.right
    }
  }
}
