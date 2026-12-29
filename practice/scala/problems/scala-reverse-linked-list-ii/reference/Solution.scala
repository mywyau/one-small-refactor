class Solution {
  def reverseBetween(head: ListNode, left: Int, right: Int): ListNode = {
    val dummy: ListNode = new ListNode(0, head)
    var before: ListNode = dummy
    locally {
      var step = 1
      while (step < left) {
        before = before.next
        step += 1
      }
    }
    val tail: ListNode = before.next
    locally {
      var step = left
      while (step < right) {
        val moved: ListNode = tail.next
        tail.next = moved.next
        moved.next = before.next
        before.next = moved
        step += 1
      }
    }
    return dummy.next
  }
}
