import { ListNode } from "./models";

export class Solution {
  reverseBetween(head: ListNode | null, left: number, right: number): ListNode | null {
    const dummy: ListNode | null = new ListNode(0, head);
    let before: ListNode | null = dummy;
    for (let step = 1; step < left; step++) {
      before = before.next!;
    }
    const tail: ListNode | null = before.next!;
    for (let step = left; step < right; step++) {
      const moved: ListNode | null = tail.next!;
      tail.next = moved.next;
      moved.next = before.next;
      before.next = moved;
    }
    return dummy.next;
  }
}
