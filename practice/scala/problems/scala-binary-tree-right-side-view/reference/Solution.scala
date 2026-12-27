class Solution {
  def rightSideView(root: TreeNode): java.util.List[java.lang.Integer] = {
    return collect(root, 0, new java.util.ArrayList[java.lang.Integer]())
  }

  private def collect(root: TreeNode, depth: Int, resultInput: java.util.List[java.lang.Integer]): java.util.List[java.lang.Integer] = {
    var result: java.util.List[java.lang.Integer] = resultInput
    if (root == null) {
      return result
    }
    if (depth == result.size()) {
      result.add(root.`val`)
    }
    result = collect(root.right, depth + 1, result)
    return collect(root.left, depth + 1, result)
  }
}
