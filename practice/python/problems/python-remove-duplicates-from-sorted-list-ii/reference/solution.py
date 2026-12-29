from models import ListNode


class Solution:
    def delete_duplicates(self, head: ListNode | None) -> ListNode | None:
        dummy = ListNode(0, head)
        tail = dummy
        current = head
        while current != None:
            last = current
            while last.next != None and last.next.val == current.val:
                last = last.next
            if current == last:
                tail.next = current
                tail = current
            current = last.next
        tail.next = None
        return dummy.next
