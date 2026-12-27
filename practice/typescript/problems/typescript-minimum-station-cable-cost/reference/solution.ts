export class Solution {
  minimumCableCost(stationCount: number, cables: number[][]): number {
    if (stationCount <= 1) {
      return 0;
    }
    const ordered: number[][] = cables.slice();
    ordered.sort((left, right) => left[2] - right[2]);
    const parents: number[] = new Array<number>(stationCount).fill(0);
    const sizes: number[] = new Array<number>(stationCount).fill(0);
    for (let station = 0; station < stationCount; station++) {
      parents[station] = station;
      sizes[station] = 1;
    }
    let connected: number = 0;
    let total: number = 0;
    for (const cable of ordered) {
      const left: number = this.find(parents, cable[0]);
      const right: number = this.find(parents, cable[1]);
      if (left !== right) {
        total += cable[2];
        connected += 1;
        if (connected === stationCount - 1) {
          return total;
        }
        if (sizes[left] < sizes[right]) {
          parents[left] = right;
          sizes[right] += sizes[left];
        } else {
          parents[right] = left;
          sizes[left] += sizes[right];
        }
      }
    }
    return -1;
  }

  private find(parents: number[], station: number): number {
    let root: number = station;
    while (parents[root] !== root) {
      parents[root] = parents[parents[root]];
      root = parents[root];
    }
    return root;
  }
}
