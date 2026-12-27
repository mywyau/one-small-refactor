class Solution {
  def addTwoNumbers(l1: ListNode, l2: ListNode): ListNode = {
    val dummy: ListNode = new ListNode(0)
    var tail: ListNode = dummy
    var first: ListNode = l1
    var second: ListNode = l2
    var carry: Int = 0
    while (first != null || second != null || carry != 0) {
      var total: Int = carry
      if (first != null) {
        total += first.`val`
        first = first.next
      }
      if (second != null) {
        total += second.`val`
        second = second.next
      }
      tail.next = new ListNode(total % 10)
      tail = tail.next
      carry = total / 10
    }
    return dummy.next
  }
}
