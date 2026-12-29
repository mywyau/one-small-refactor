from models import ListNode


class Solution:
    def sort_list(self, head: ListNode | None) -> ListNode | None:
        if head == None or head.next == None:
            return head
        slow = head
        fast = head.next
        while fast != None and fast.next != None:
            slow = slow.next
            fast = fast.next.next
        right = slow.next
        slow.next = None
        return self.merge_lists(self.sort_list(head), self.sort_list(right))

    def merge_lists(self, left: ListNode | None, right: ListNode | None) -> ListNode | None:
        dummy = ListNode(0)
        tail = dummy
        a = left
        b = right
        while a != None and b != None:
            if a.val <= b.val:
                tail.next = a
                a = a.next
            else:
                tail.next = b
                b = b.next
            tail = tail.next
        if a != None:
            tail.next = a
        else:
            tail.next = b
        return dummy.next
