class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode low = new ListNode(0);
        ListNode high = new ListNode(0);
        ListNode lowTail = low;
        ListNode highTail = high;
        ListNode current = head;
        while (current != null) {
            if (current.val < x) {
                lowTail.next = current;
                lowTail = current;
            } else {
                highTail.next = current;
                highTail = current;
            }
            current = current.next;
        }
        highTail.next = null;
        lowTail.next = high.next;
        return low.next;
    }
}
