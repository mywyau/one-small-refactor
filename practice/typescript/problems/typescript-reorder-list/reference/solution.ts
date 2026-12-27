import { ListNode } from "./models";

export class Solution {
  reorderList(head: ListNode | null): void {
    if (head === null || head.next === null) {
      return;
    }
    let slow = head;
    let fast = head;
    while (fast.next !== null && fast.next.next !== null) {
      slow = slow.next!;
      fast = fast.next.next;
    }
    let second: ListNode | null = slow.next;
    slow.next = null;
    let reversedHalf: ListNode | null = null;
    while (second !== null) {
      const nextNode: ListNode | null = second.next;
      second.next = reversedHalf;
      reversedHalf = second;
      second = nextNode;
    }
    let first: ListNode | null = head;
    while (reversedHalf !== null && first !== null) {
      const firstNext: ListNode | null = first.next;
      const secondNext: ListNode | null = reversedHalf.next;
      first.next = reversedHalf;
      reversedHalf.next = firstNext;
      first = firstNext;
      reversedHalf = secondNext;
    }
  }
}
