import scala.collection.mutable

class Solution {
  def buildTree(inorder: Array[Int], postorder: Array[Int]): TreeNode = {
    val positions: mutable.Map[Int, Int] = mutable.Map.empty[Int, Int]
    locally {
      var index = 0
      while (index < inorder.length) {
        positions(inorder(index)) = index
        index += 1
      }
    }
    return build(postorder, positions, 0, inorder.length, postorder.length)
  }

  private def build(postorder: Array[Int], positions: mutable.Map[Int, Int], start: Int, end: Int, postEnd: Int): TreeNode = {
    if (start >= end) {
      return null
    }
    val value: Int = postorder(postEnd - 1)
    val middle: Int = positions.getOrElse(value, 0)
    val left: TreeNode = build(postorder, positions, start, middle, postEnd - (end - middle))
    val right: TreeNode = build(postorder, positions, middle + 1, end, postEnd - 1)
    return new TreeNode(value, left, right)
  }
}
