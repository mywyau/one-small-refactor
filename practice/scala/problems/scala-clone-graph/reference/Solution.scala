import scala.collection.mutable
import scala.jdk.CollectionConverters.*

class Solution {
  def cloneGraph(node: Node): Node = {
    return copy(node, mutable.Map.empty[Node, Node])
  }

  private def copy(node: Node, copied: mutable.Map[Node, Node]): Node = {
    if (node == null) {
      return null
    }
    val existing: Node = copied.getOrElse(node, null)
    if (existing != null) {
      return existing
    }
    val cloned: Node = new Node(node.`val`)
    copied(node) = cloned
    for (neighbour <- node.neighbors.asScala) {
      val nextNode: Node = copy(neighbour, copied)
      if (nextNode != null) {
        cloned.neighbors.add(nextNode)
      }
    }
    return cloned
  }
}
