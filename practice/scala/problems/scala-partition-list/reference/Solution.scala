class Solution {
  def partition(head: ListNode, x: Int): ListNode = {
    val low: ListNode = new ListNode(0)
    val high: ListNode = new ListNode(0)
    var lowTail: ListNode = low
    var highTail: ListNode = high
    var current: ListNode = head
    while (current != null) {
      if (current.`val` < x) {
        lowTail.next = current
        lowTail = current
      } else {
        highTail.next = current
        highTail = current
      }
      current = current.next
    }
    highTail.next = null
    lowTail.next = high.next
    return low.next
  }
}
