import { ListNode } from "./models";

export class Solution {
  mergeTwoLists(list1: ListNode | null, list2: ListNode | null): ListNode | null {
    const dummy: ListNode | null = new ListNode(0);
    let tail: ListNode | null = dummy;
    let first: ListNode | null = list1;
    let second: ListNode | null = list2;
    while (first !== null && second !== null) {
      if (first.val <= second.val) {
        tail.next = first;
        first = first.next;
      } else {
        tail.next = second;
        second = second.next;
      }
      tail = tail.next;
    }
    if (first !== null) {
      tail.next = first;
    } else {
      tail.next = second;
    }
    return dummy.next;
  }
}
