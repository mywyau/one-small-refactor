import { QuadNode } from "./models";

export class Solution {
  construct(grid: number[][]): QuadNode {
    const size: number = grid.length;
    const sums: number[][] = Array.from({ length: size + 1 }, () => new Array<number>(size + 1).fill(0));
    for (let row = 0; row < size; row++) {
      for (let col = 0; col < size; col++) {
        sums[row + 1][col + 1] = grid[row][col] + sums[row][col + 1] + sums[row + 1][col] - sums[row][col];
      }
    }
    return this.build(sums, 0, 0, size);
  }

  private build(sums: number[][], row: number, col: number, size: number): QuadNode {
    const bottom: number = row + size;
    const right: number = col + size;
    const count: number = sums[bottom][right] - sums[row][right] - sums[bottom][col] + sums[row][col];
    if (count === 0 || count === size * size) {
      return new QuadNode(count > 0, true);
    }
    const half: number = Math.trunc(size / 2);
    const topLeft: QuadNode = this.build(sums, row, col, half);
    const topRight: QuadNode = this.build(sums, row, col + half, half);
    const bottomLeft: QuadNode = this.build(sums, row + half, col, half);
    const bottomRight: QuadNode = this.build(sums, row + half, col + half, half);
    return new QuadNode(false, false, topLeft, topRight, bottomLeft, bottomRight);
  }
}
