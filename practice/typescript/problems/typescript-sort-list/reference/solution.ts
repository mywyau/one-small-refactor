import { ListNode } from "./models";

export class Solution {
  sortList(head: ListNode | null): ListNode | null {
    if (head === null || head.next === null) {
      return head;
    }
    let slow: ListNode | null = head;
    let fast: ListNode | null = head.next;
    while (fast !== null && fast.next !== null) {
      slow = slow.next!;
      fast = fast.next.next;
    }
    const right: ListNode | null = slow.next;
    slow.next = null;
    return this.mergeLists(this.sortList(head), this.sortList(right));
  }

  private mergeLists(left: ListNode | null, right: ListNode | null): ListNode | null {
    const dummy: ListNode | null = new ListNode(0);
    let tail: ListNode | null = dummy;
    let a: ListNode | null = left;
    let b: ListNode | null = right;
    while (a !== null && b !== null) {
      if (a.val <= b.val) {
        tail.next = a;
        a = a.next;
      } else {
        tail.next = b;
        b = b.next;
      }
      tail = tail.next!;
    }
    if (a !== null) {
      tail.next = a;
    } else {
      tail.next = b;
    }
    return dummy.next;
  }
}
