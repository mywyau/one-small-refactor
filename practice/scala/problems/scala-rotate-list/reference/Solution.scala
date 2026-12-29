class Solution {
  def rotateRight(head: ListNode, k: Int): ListNode = {
    if (head == null) {
      return null
    }
    var tail: ListNode = head
    var length: Int = 1
    while (tail.next != null) {
      tail = tail.next
      length += 1
    }
    val shift: Int = k % length
    if (shift == 0) {
      return head
    }
    tail.next = head
    var newTail: ListNode = head
    locally {
      var step = 1
      while (step < length - shift) {
        newTail = newTail.next
        step += 1
      }
    }
    val result: ListNode = newTail.next
    newTail.next = null
    return result
  }
}
