class Solution {
  def removeNthFromEnd(head: ListNode, n: Int): ListNode = {
    val dummy: ListNode = new ListNode(0)
    dummy.next = head
    var fast: ListNode = dummy
    locally {
      var step = 0
      while (step < n) {
        fast = fast.next
        step += 1
      }
    }
    var slow: ListNode = dummy
    while (fast.next != null) {
      fast = fast.next
      slow = slow.next
    }
    slow.next = slow.next.next
    return dummy.next
  }
}
