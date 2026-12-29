import { ListNode } from "./models";

export class Solution {
  partition(head: ListNode | null, x: number): ListNode | null {
    const low: ListNode | null = new ListNode(0);
    const high: ListNode | null = new ListNode(0);
    let lowTail: ListNode | null = low;
    let highTail: ListNode | null = high;
    let current: ListNode | null = head;
    while (current !== null) {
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
