import type { TreeNode } from "./models";

export class BSTIterator {
  private pending: TreeNode[] = [];

  constructor(root: TreeNode | null) {
    this.pushLeft(root);
  }

  next(): number {
    const node = this.pending.pop()!;
    this.pushLeft(node.right);
    return node.val;
  }

  hasNext(): boolean {
    return this.pending.length > 0;
  }

  private pushLeft(node: TreeNode | null): void {
    while (node !== null) {
      this.pending.push(node);
      node = node.left;
    }
  }
}
