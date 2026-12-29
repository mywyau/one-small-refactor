class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null) {
            return null;
        }
        ListNode tail = head;
        int length = 1;
        while (tail.next != null) {
            tail = tail.next;
            length += 1;
        }
        int shift = k % length;
        if (shift == 0) {
            return head;
        }
        tail.next = head;
        ListNode newTail = head;
        for (int step = 1; step < length - shift; step++) {
            newTail = newTail.next;
        }
        ListNode result = newTail.next;
        newTail.next = null;
        return result;
    }
}
