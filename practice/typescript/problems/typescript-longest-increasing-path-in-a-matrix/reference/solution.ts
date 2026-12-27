export class Solution {
  longestIncreasingPath(matrix: number[][]): number {
    if (matrix.length === 0 || matrix[0].length === 0) {
      return 0;
    }
    const lengths: number[][] = Array.from({ length: matrix.length }, () => new Array<number>(matrix[0].length).fill(0));
    let best: number = 0;
    const directions: number[] = [1, 0, -1, 0, 1];
    for (let row = 0; row < matrix.length; row++) {
      for (let column = 0; column < matrix[0].length; column++) {
        best = Math.max(best, this.visit(matrix, lengths, directions, row, column));
      }
    }
    return best;
  }

  private visit(matrix: number[][], lengths: number[][], directions: number[], row: number, column: number): number {
    if (lengths[row][column] > 0) {
      return lengths[row][column];
    }
    let best: number = 1;
    for (let direction = 0; direction < 4; direction++) {
      const r: number = row + directions[direction];
      const c: number = column + directions[direction + 1];
      if (r >= 0 && r < matrix.length && c >= 0 && c < matrix[0].length && matrix[r][c] > matrix[row][column]) {
        best = Math.max(best, 1 + this.visit(matrix, lengths, directions, r, c));
      }
    }
    lengths[row][column] = best;
    return best;
  }
}
