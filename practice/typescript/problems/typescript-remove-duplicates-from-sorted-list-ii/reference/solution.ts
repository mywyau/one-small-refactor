import { ListNode } from "./models";

export class Solution {
  deleteDuplicates(head: ListNode | null): ListNode | null {
    const dummy: ListNode | null = new ListNode(0, head);
    let tail: ListNode | null = dummy;
    let current: ListNode | null = head;
    while (current !== null) {
      let last: ListNode | null = current;
      while (last.next !== null && last.next.val === current.val) {
        last = last.next;
      }
      if (current === last) {
        tail.next = current;
        tail = current;
      }
      current = last.next;
    }
    tail.next = null;
    return dummy.next;
  }
}
