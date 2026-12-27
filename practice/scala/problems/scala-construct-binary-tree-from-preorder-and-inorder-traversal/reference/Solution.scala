import scala.collection.mutable

class Solution {
  def buildTree(preorder: Array[Int], inorder: Array[Int]): TreeNode = {
    val positions: mutable.Map[Int, Int] = mutable.Map.empty[Int, Int]
    locally {
      var index = 0
      while (index < inorder.length) {
        positions(inorder(index)) = index
        index += 1
      }
    }
    return build(preorder, positions, 0, 0, inorder.length)
  }

  private def build(preorder: Array[Int], positions: mutable.Map[Int, Int], start: Int, left: Int, right: Int): TreeNode = {
    if (left >= right) {
      return null
    }
    val value: Int = preorder(start)
    val index: Int = positions.getOrElse(value, 0)
    val root: TreeNode = new TreeNode(value)
    root.left = build(preorder, positions, start + 1, left, index)
    root.right = build(preorder, positions, start + 1 + index - left, index + 1, right)
    return root
  }
}
