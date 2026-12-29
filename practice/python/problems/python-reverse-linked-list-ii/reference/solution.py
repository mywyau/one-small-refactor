from models import ListNode


class Solution:
    def reverse_between(self, head: ListNode | None, left: int, right: int) -> ListNode | None:
        dummy = ListNode(0, head)
        before = dummy
        for step in range(1, left):
            before = before.next
        tail = before.next
        for step in range(left, right):
            moved = tail.next
            tail.next = moved.next
            moved.next = before.next
            before.next = moved
        return dummy.next
