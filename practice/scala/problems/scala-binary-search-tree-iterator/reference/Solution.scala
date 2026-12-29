import scala.collection.mutable

class BSTIterator(root: TreeNode):
  private val pending = mutable.ArrayDeque.empty[TreeNode]
  pushLeft(root)

  def next(): Int =
    val node = pending.removeLast()
    pushLeft(node.right)
    node.`val`

  def hasNext(): Boolean =
    pending.nonEmpty

  private def pushLeft(start: TreeNode): Unit =
    var node = start
    while node != null do
      pending.append(node)
      node = node.left
