class Solution {
  def mergeKLists(lists: Array[ListNode]): ListNode = {
    if (lists.length == 0) {
      return null
    }
    val merged: Array[ListNode] = lists.clone()
    var width: Int = 1
    while (width < merged.length) {
      var index: Int = 0
      while (index + width < merged.length) {
        merged(index) = mergePair(merged(index), merged(index + width))
        index += width * 2
      }
      width *= 2
    }
    return merged(0)
  }

  private def mergePair(left: ListNode, right: ListNode): ListNode = {
    val dummy: ListNode = new ListNode(0)
    var tail: ListNode = dummy
    var first: ListNode = left
    var second: ListNode = right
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
