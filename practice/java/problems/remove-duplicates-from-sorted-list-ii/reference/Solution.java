class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode tail = dummy;
        ListNode current = head;
        while (current != null) {
            ListNode last = current;
            while (last.next != null && last.next.val == current.val) {
                last = last.next;
            }
            if (current == last) {
                tail.next = current;
                tail = current;
            }
            current = last.next;
        }
        tail.next = null;
        return dummy.next;
    }
}
