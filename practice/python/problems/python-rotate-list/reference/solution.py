from models import ListNode


class Solution:
    def rotate_right(self, head: ListNode | None, k: int) -> ListNode | None:
        if head == None:
            return None
        tail = head
        length = 1
        while tail.next != None:
            tail = tail.next
            length += 1
        shift = k % length
        if shift == 0:
            return head
        tail.next = head
        newTail = head
        for step in range(1, length - shift):
            newTail = newTail.next
        result = newTail.next
        newTail.next = None
        return result
