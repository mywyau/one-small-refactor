class Solution {
  def mergeTwoLists(list1: ListNode, list2: ListNode): ListNode = {
    val dummy: ListNode = new ListNode(0)
    var tail: ListNode = dummy
    var first: ListNode = list1
    var second: ListNode = list2
    while (first != null && second != null) {
      if (first.`val` <= second.`val`) {
        tail.next = first
        first = first.next
      } else {
        tail.next = second
        second = second.next
      }
      tail = tail.next
    }
    if (first != null) {
      tail.next = first
    } else {
      tail.next = second
    }
    return dummy.next
  }
}
