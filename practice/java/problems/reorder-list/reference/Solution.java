class Solution {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = slow.next;
        slow.next = null;
        ListNode reversedHalf = null;
        while (second != null) {
            ListNode nextNode = second.next;
            second.next = reversedHalf;
            reversedHalf = second;
            second = nextNode;
        }
        ListNode first = head;
        while (reversedHalf != null && first != null) {
            ListNode firstNext = first.next;
            ListNode secondNext = reversedHalf.next;
            first.next = reversedHalf;
            reversedHalf.next = firstNext;
            first = firstNext;
            reversedHalf = secondNext;
        }
    }
}
