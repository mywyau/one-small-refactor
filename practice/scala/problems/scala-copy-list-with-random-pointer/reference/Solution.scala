import scala.collection.mutable

class Solution {
  def copyRandomList(head: Node): Node = {
    val copies: mutable.Map[Node, Node] = mutable.Map.empty[Node, Node]
    var current: Node = head
    while (current != null) {
      copies(current) = new Node(current.`val`)
      current = current.next
    }
    current = head
    while (current != null) {
      val copy: Node = copies.getOrElse(current, null)
      if (copy != null) {
        copy.next = copies.getOrElse(current.next, null)
        copy.random = copies.getOrElse(current.random, null)
      }
      current = current.next
    }
    return copies.getOrElse(head, null)
  }
}
