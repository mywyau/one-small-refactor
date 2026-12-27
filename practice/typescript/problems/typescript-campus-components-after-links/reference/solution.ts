export class Solution {
  componentsAfterLinks(buildings: number, links: number[][]): number[] {
    const parents: number[] = new Array<number>(buildings).fill(0);
    const sizes: number[] = new Array<number>(buildings).fill(0);
    for (let building = 0; building < buildings; building++) {
      parents[building] = building;
      sizes[building] = 1;
    }
    let groups: number = buildings;
    const history: number[] = new Array<number>(links.length).fill(0);
    for (let index = 0; index < links.length; index++) {
      const left: number = this.find(parents, links[index][0]);
      const right: number = this.find(parents, links[index][1]);
      if (left !== right) {
        groups -= 1;
        if (sizes[left] < sizes[right]) {
          parents[left] = right;
          sizes[right] += sizes[left];
        } else {
          parents[right] = left;
          sizes[left] += sizes[right];
        }
      }
      history[index] = groups;
    }
    return history;
  }

  private find(parents: number[], building: number): number {
    let root: number = building;
    while (parents[root] !== root) {
      parents[root] = parents[parents[root]];
      root = parents[root];
    }
    return root;
  }
}
