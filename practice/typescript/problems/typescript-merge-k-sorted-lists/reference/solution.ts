import { ListNode } from "./models";

export class Solution {
  mergeKLists(lists: (ListNode | null)[]): ListNode | null {
    if (lists.length === 0) {
      return null;
    }
    const merged: (ListNode | null)[] = lists.slice();
    let width: number = 1;
    while (width < merged.length) {
      let index: number = 0;
      while (index + width < merged.length) {
        merged[index] = this.mergePair(merged[index], merged[index + width]);
        index += width * 2;
      }
      width *= 2;
    }
    return merged[0];
  }

  private mergePair(left: ListNode | null, right: ListNode | null): ListNode | null {
    const dummy: ListNode | null = new ListNode(0);
    let tail: ListNode | null = dummy;
    let first: ListNode | null = left;
    let second: ListNode | null = right;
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
