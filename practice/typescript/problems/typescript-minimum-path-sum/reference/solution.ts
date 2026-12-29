export class Solution {
  minPathSum(grid: number[][]): number {
    const costs: number[] = new Array<number>(grid[0].length).fill(0);
    costs[0] = grid[0][0];
    for (let col = 1; col < costs.length; col++) {
      costs[col] = costs[col - 1] + grid[0][col];
    }
    for (let row = 1; row < grid.length; row++) {
      costs[0] += grid[row][0];
      for (let col = 1; col < costs.length; col++) {
        costs[col] = grid[row][col] + Math.min(costs[col], costs[col - 1]);
      }
    }
    return costs[costs.length - 1];
  }
}
