class Solution {
  def deleteDuplicates(head: ListNode): ListNode = {
    val dummy: ListNode = new ListNode(0, head)
    var tail: ListNode = dummy
    var current: ListNode = head
    while (current != null) {
      var last: ListNode = current
      while (last.next != null && last.next.`val` == current.`val`) {
        last = last.next
      }
      if (current == last) {
        tail.next = current
        tail = current
      }
      current = last.next
    }
    tail.next = null
    return dummy.next
  }
}
