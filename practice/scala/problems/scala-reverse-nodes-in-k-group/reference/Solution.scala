class Solution {
  def reverseKGroup(head: ListNode, k: Int): ListNode = {
    val dummy: ListNode = new ListNode(0)
    dummy.next = head
    var previousGroup: ListNode = dummy
    while (previousGroup.next != null) {
      var last: ListNode = previousGroup
      var count: Int = 0
      while (count < k && last != null) {
        last = last.next
        count += 1
      }
      if (last == null) {
        return dummy.next
      }
      val nextGroup: ListNode = last.next
      val first: ListNode = previousGroup.next
      var current: ListNode = first
      var reversedPart: ListNode = nextGroup
      while (current != nextGroup && current != null) {
        val following: ListNode = current.next
        current.next = reversedPart
        reversedPart = current
        current = following
      }
      previousGroup.next = last
      previousGroup = first
    }
    return dummy.next
  }
}
