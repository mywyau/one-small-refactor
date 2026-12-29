class Solution {
  def connect(root: NextTreeNode): NextTreeNode = {
    var level: NextTreeNode = root
    if (level != null) {
      level.next = null
    }
    while (level != null) {
      val dummy: NextTreeNode = new NextTreeNode(0)
      var tail: NextTreeNode = dummy
      var current: NextTreeNode = level
      while (current != null) {
        if (current.left != null) {
          tail.next = current.left
          tail = current.left
        }
        if (current.right != null) {
          tail.next = current.right
          tail = current.right
        }
        current = current.next
      }
      tail.next = null
      level = dummy.next
    }
    return root
  }
}
