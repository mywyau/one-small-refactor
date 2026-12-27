export class Solution {
  minCostConnectPoints(points: number[][]): number {
    if (points.length === 0) {
      return 0;
    }
    const added: boolean[] = new Array<boolean>(points.length).fill(false);
    const cheapest: number[] = new Array<number>(points.length).fill(0);
    for (let index = 1; index < points.length; index++) {
      cheapest[index] = 2147483647;
    }
    let total: number = 0;
    for (let step = 0; step < points.length; step++) {
      let nearest: number = -1;
      for (let index = 0; index < points.length; index++) {
        if (!added[index] && (nearest < 0 || cheapest[index] < cheapest[nearest])) {
          nearest = index;
        }
      }
      added[nearest] = true;
      total += cheapest[nearest];
      for (let index = 0; index < points.length; index++) {
        if (!added[index]) {
          const distance: number = Math.abs(points[nearest][0] - points[index][0]) + Math.abs(points[nearest][1] - points[index][1]);
          cheapest[index] = Math.min(cheapest[index], distance);
        }
      }
    }
    return total;
  }
}
