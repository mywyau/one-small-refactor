import { ListNode } from "./models";

export class Solution {
  rotateRight(head: ListNode | null, k: number): ListNode | null {
    if (head === null) {
      return null;
    }
    let tail: ListNode | null = head;
    let length: number = 1;
    while (tail.next !== null) {
      tail = tail.next;
      length += 1;
    }
    const shift: number = k % length;
    if (shift === 0) {
      return head;
    }
    tail.next = head;
    let newTail: ListNode | null = head;
    for (let step = 1; step < length - shift; step++) {
      newTail = newTail.next!;
    }
    const result: ListNode | null = newTail.next;
    newTail.next = null;
    return result;
  }
}
