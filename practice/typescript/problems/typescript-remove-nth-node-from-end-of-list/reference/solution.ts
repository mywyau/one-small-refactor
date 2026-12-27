import { ListNode } from "./models";

export class Solution {
  removeNthFromEnd(head: ListNode | null, n: number): ListNode | null {
    const dummy = new ListNode(0, head);
    let fast = dummy;
    for (let step = 0; step < n; step++) {
      fast = fast.next!;
    }
    let slow = dummy;
    while (fast.next !== null) {
      fast = fast.next;
      slow = slow.next!;
    }
    slow.next = slow.next!.next;
    return dummy.next;
  }
}
