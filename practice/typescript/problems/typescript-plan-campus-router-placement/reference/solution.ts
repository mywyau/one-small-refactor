export class Solution {
  maximumCoverageScore(scores: number[], links: number[][]): number {
    if (scores.length === 0) {
      return 0;
    }
    const degrees: number[] = new Array<number>(scores.length).fill(0);
    for (const link of links) {
      degrees[link[0]] += 1;
      degrees[link[1]] += 1;
    }
    const neighbours: number[][] = Array.from({ length: scores.length }, () => new Array<number>(0).fill(0));
    for (let building = 0; building < scores.length; building++) {
      neighbours[building] = new Array<number>(degrees[building]).fill(0);
      degrees[building] = 0;
    }
    for (const link of links) {
      const left: number = link[0];
      const right: number = link[1];
      neighbours[left][degrees[left]] = right;
      neighbours[right][degrees[right]] = left;
      degrees[left] += 1;
      degrees[right] += 1;
    }
    const use: number[] = new Array<number>(scores.length).fill(0);
    const skip: number[] = new Array<number>(scores.length).fill(0);
    this.visit(0, -1, scores, neighbours, use, skip);
    return Math.max(use[0], skip[0]);
  }

  private visit(building: number, parent: number, scores: number[], neighbours: number[][], use: number[], skip: number[]): void {
    use[building] = scores[building];
    for (const child of neighbours[building]) {
      if (child !== parent) {
        this.visit(child, building, scores, neighbours, use, skip);
        use[building] += skip[child];
        skip[building] += Math.max(use[child], skip[child]);
      }
    }
  }
}
