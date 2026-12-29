class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        for (int step = 1; step < left; step++) {
            before = before.next;
        }
        ListNode tail = before.next;
        for (int step = left; step < right; step++) {
            ListNode moved = tail.next;
            tail.next = moved.next;
            moved.next = before.next;
            before.next = moved;
        }
        return dummy.next;
    }
}
