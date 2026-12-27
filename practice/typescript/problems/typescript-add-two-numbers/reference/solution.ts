import { ListNode } from "./models";

export class Solution {
  addTwoNumbers(l1: ListNode | null, l2: ListNode | null): ListNode | null {
    const dummy: ListNode | null = new ListNode(0);
    let tail: ListNode | null = dummy;
    let first: ListNode | null = l1;
    let second: ListNode | null = l2;
    let carry: number = 0;
    while (first !== null || second !== null || carry !== 0) {
      let total: number = carry;
      if (first !== null) {
        total += first.val;
        first = first.next;
      }
      if (second !== null) {
        total += second.val;
        second = second.next;
      }
      tail.next = new ListNode(total % 10);
      tail = tail.next;
      carry = Math.trunc(total / 10);
    }
    return dummy.next;
  }
}
