import { ListNode } from "./models";

export class Solution {
  reverseKGroup(head: ListNode | null, k: number): ListNode | null {
    const dummy: ListNode | null = new ListNode(0);
    dummy.next = head;
    let previousGroup: ListNode | null = dummy;
    while (previousGroup.next !== null) {
      let last: ListNode | null = previousGroup;
      let count: number = 0;
      while (count < k && last !== null) {
        last = last.next;
        count += 1;
      }
      if (last === null) {
        return dummy.next;
      }
      const nextGroup: ListNode | null = last.next;
      const first: ListNode | null = previousGroup.next;
      let current: ListNode | null = first;
      let reversedPart: ListNode | null = nextGroup;
      while (current !== nextGroup && current !== null) {
        const following: ListNode | null = current.next;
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
