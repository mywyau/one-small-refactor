export class Solution {
  validTree(n: number, edges: number[][]): boolean {
    if (edges.length !== n - 1) {
      return false;
    }
    const parents: number[] = new Array<number>(n).fill(0);
    const sizes: number[] = new Array<number>(n).fill(0);
    for (let nodeIndex = 0; nodeIndex < n; nodeIndex++) {
      parents[nodeIndex] = nodeIndex;
      sizes[nodeIndex] = 1;
    }
    for (const edge of edges) {
      const left: number = this.find(parents, edge[0]);
      const right: number = this.find(parents, edge[1]);
      if (left === right) {
        return false;
      }
      if (sizes[left] < sizes[right]) {
        parents[left] = right;
        sizes[right] += sizes[left];
      } else {
        parents[right] = left;
        sizes[left] += sizes[right];
      }
    }
    return true;
  }

  private find(parents: number[], nodeIndex: number): number {
    let root: number = nodeIndex;
    while (parents[root] !== root) {
      parents[root] = parents[parents[root]];
      root = parents[root];
    }
    return root;
  }
}
