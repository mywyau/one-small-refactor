import { NextTreeNode } from "./models";

export class Solution {
  connect(root: NextTreeNode | null): NextTreeNode | null {
    let level: NextTreeNode | null = root;
    if (level !== null) {
      level.next = null;
    }
    while (level !== null) {
      const dummy: NextTreeNode | null = new NextTreeNode(0);
      let tail: NextTreeNode | null = dummy;
      let current: NextTreeNode | null = level;
      while (current !== null) {
        if (current.left !== null) {
          tail.next = current.left;
          tail = current.left;
        }
        if (current.right !== null) {
          tail.next = current.right;
          tail = current.right;
        }
        current = current.next;
      }
      tail.next = null;
      level = dummy.next;
    }
    return root;
  }
}
