class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode previousGroup = dummy;
        while (previousGroup.next != null) {
            ListNode last = previousGroup;
            int count = 0;
            while (count < k && last != null) {
                last = last.next;
                count += 1;
            }
            if (last == null) {
                return dummy.next;
            }
            ListNode nextGroup = last.next;
            ListNode first = previousGroup.next;
            ListNode current = first;
            ListNode reversedPart = nextGroup;
            while (current != nextGroup && current != null) {
                ListNode following = current.next;
                current.next = reversedPart;
                reversedPart = current;
                current = following;
            }
            previousGroup.next = last;
            previousGroup = first;
        }
        return dummy.next;
    }
}
