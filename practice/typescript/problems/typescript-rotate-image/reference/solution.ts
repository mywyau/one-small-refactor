export class Solution {
  rotate(matrix: number[][]): void {
    const size: number = matrix.length;
    for (let row = 0; row < size; row++) {
      for (let column = row + 1; column < size; column++) {
        const saved: number = matrix[row][column];
        matrix[row][column] = matrix[column][row];
        matrix[column][row] = saved;
      }
    }
    for (const row of matrix) {
      for (let left = 0; left < Math.trunc(size / 2); left++) {
        const right: number = size - 1 - left;
        const saved: number = row[left];
        row[left] = row[right];
        row[right] = saved;
      }
    }
  }
}
