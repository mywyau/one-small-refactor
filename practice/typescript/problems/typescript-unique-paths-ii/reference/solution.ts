export class Solution {
  uniquePathsWithObstacles(obstacleGrid: number[][]): number {
    const paths: number[] = new Array<number>(obstacleGrid[0].length).fill(0);
    paths[0] = 1;
    for (const row of obstacleGrid) {
      for (let col = 0; col < row.length; col++) {
        if (row[col] === 1) {
          paths[col] = 0;
        } else if (col > 0) {
          paths[col] += paths[col - 1];
        }
      }
    }
    return paths[paths.length - 1];
  }
}
