class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0) {
            return null;
        }
        ListNode[] merged = lists.clone();
        int width = 1;
        while (width < merged.length) {
            int index = 0;
            while (index + width < merged.length) {
                merged[index] = mergePair(merged[index], merged[index + width]);
                index += width * 2;
            }
            width *= 2;
        }
        return merged[0];
    }

    private ListNode mergePair(ListNode left, ListNode right) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        ListNode first = left;
        ListNode second = right;
        while (first != null && second != null) {
            if (first.val <= second.val) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }
            tail = tail.next;
        }
        if (first != null) {
            tail.next = first;
        } else {
            tail.next = second;
        }
        return dummy.next;
    }
}
