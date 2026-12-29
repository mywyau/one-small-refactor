class Solution {
  def sortList(head: ListNode): ListNode = {
    if (head == null || head.next == null) {
      return head
    }
    var slow: ListNode = head
    var fast: ListNode = head.next
    while (fast != null && fast.next != null) {
      slow = slow.next
      fast = fast.next.next
    }
    val right: ListNode = slow.next
    slow.next = null
    return mergeLists(sortList(head), sortList(right))
  }

  private def mergeLists(left: ListNode, right: ListNode): ListNode = {
    val dummy: ListNode = new ListNode(0)
    var tail: ListNode = dummy
    var a: ListNode = left
    var b: ListNode = right
    while (a != null && b != null) {
      if (a.`val` <= b.`val`) {
        tail.next = a
        a = a.next
      } else {
        tail.next = b
        b = b.next
      }
      tail = tail.next
    }
    if (a != null) {
      tail.next = a
    } else {
      tail.next = b
    }
    return dummy.next
  }
}
