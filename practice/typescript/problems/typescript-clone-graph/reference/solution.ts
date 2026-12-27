import { GraphNode } from "./models";

export class Solution {
  cloneGraph(node: GraphNode | null): GraphNode | null {
    return this.copy(node, new Map<GraphNode | null, GraphNode | null>());
  }

  private copy(node: GraphNode | null, copied: Map<GraphNode | null, GraphNode | null>): GraphNode | null {
    if (node === null) {
      return null;
    }
    const existing: GraphNode | null = (copied.get(node) ?? null);
    if (existing !== null) {
      return existing;
    }
    const cloned: GraphNode | null = new GraphNode(node.val);
    copied.set(node, cloned);
    for (const neighbour of node.neighbors) {
      const nextNode: GraphNode | null = this.copy(neighbour, copied);
      if (nextNode !== null) {
        cloned.neighbors.push(nextNode);
      }
    }
    return cloned;
  }
}
