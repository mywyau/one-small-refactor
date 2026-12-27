import { RandomNode } from "./models";

export class Solution {
  copyRandomList(head: RandomNode | null): RandomNode | null {
    const copies: Map<RandomNode | null, RandomNode | null> = new Map<RandomNode | null, RandomNode | null>();
    let current: RandomNode | null = head;
    while (current !== null) {
      copies.set(current, new RandomNode(current.val));
      current = current.next;
    }
    current = head;
    while (current !== null) {
      const copy: RandomNode | null = (copies.get(current) ?? null);
      if (copy !== null) {
        copy.next = (copies.get(current.next) ?? null);
        copy.random = (copies.get(current.random) ?? null);
      }
      current = current.next;
    }
    return (copies.get(head) ?? null);
  }
}
