class Solution {
  def getMinimumDifference(root: TreeNode): Int = {
    val state: Array[Int] = Array(0, 0, 2147483647)
    visit(root, state)
    return state(2)
  }

  private def visit(nodeValue: TreeNode, state: Array[Int]): Unit = {
    if (nodeValue == null) {
      return
    }
    visit(nodeValue.left, state)
    if (state(0) == 1) {
      state(2) = math.min(state(2), nodeValue.`val` - state(1))
    }
    state(0) = 1
    state(1) = nodeValue.`val`
    visit(nodeValue.right, state)
  }
}
