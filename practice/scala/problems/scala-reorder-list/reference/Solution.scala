class Solution {
  def reorderList(head: ListNode): Unit = {
    if (head == null || head.next == null) {
      return
    }
    var slow: ListNode = head
    var fast: ListNode = head
    while (fast.next != null && fast.next.next != null) {
      slow = slow.next
      fast = fast.next.next
    }
    var second: ListNode = slow.next
    slow.next = null
    var reversedHalf: ListNode = null
    while (second != null) {
      val nextNode: ListNode = second.next
      second.next = reversedHalf
      reversedHalf = second
      second = nextNode
    }
    var first: ListNode = head
    while (reversedHalf != null && first != null) {
      val firstNext: ListNode = first.next
      val secondNext: ListNode = reversedHalf.next
      first.next = reversedHalf
      reversedHalf.next = firstNext
      first = firstNext
      reversedHalf = secondNext
    }
  }
}
