from models import ListNode


class Solution:
    def partition(self, head: ListNode | None, x: int) -> ListNode | None:
        low = ListNode(0)
        high = ListNode(0)
        lowTail = low
        highTail = high
        current = head
        while current != None:
            if current.val < x:
                lowTail.next = current
                lowTail = current
            else:
                highTail.next = current
                highTail = current
            current = current.next
        highTail.next = None
        lowTail.next = high.next
        return low.next
