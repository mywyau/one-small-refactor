export class ListNode {
  constructor(public val = 0, public next: ListNode | null = null) {}
}

export class TreeNode {
  constructor(public val = 0, public left: TreeNode | null = null, public right: TreeNode | null = null) {}
}

export class GraphNode {
  constructor(public val = 0, public neighbors: GraphNode[] = []) {}
}

export class RandomNode {
  constructor(public val = 0, public next: RandomNode | null = null, public random: RandomNode | null = null) {}
}

export class NextTreeNode {
  next: NextTreeNode | null = null;

  constructor(public val = 0, public left: NextTreeNode | null = null, public right: NextTreeNode | null = null) {}
}

export class QuadNode {
  constructor(
    public val: boolean,
    public isLeaf: boolean,
    public topLeft: QuadNode | null = null,
    public topRight: QuadNode | null = null,
    public bottomLeft: QuadNode | null = null,
    public bottomRight: QuadNode | null = null,
  ) {}
}
