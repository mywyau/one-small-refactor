export class Solution {
  minimumTotal(triangle: number[][]): number {
    const rows: number = triangle.length;
    const costs: number[] = new Array<number>(rows).fill(0);
    for (let col = 0; col < rows; col++) {
      costs[col] = triangle[rows - 1][col];
    }
    for (let row = rows - 2; row > -1; row--) {
      for (let col = 0; col < row + 1; col++) {
        costs[col] = triangle[row][col] + Math.min(costs[col], costs[col + 1]);
      }
    }
    return costs[0];
  }
}
