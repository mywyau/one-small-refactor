export class Solution {
  setZeroes(matrix: number[][]): void {
    if (matrix.length === 0 || matrix[0].length === 0) {
      return;
    }
    let firstColumn: boolean = false;
    let firstRow: boolean = false;
    for (const row of matrix) {
      firstColumn = firstColumn || row[0] === 0;
    }
    for (const value of matrix[0]) {
      firstRow = firstRow || value === 0;
    }
    for (let row = 1; row < matrix.length; row++) {
      for (let column = 1; column < matrix[0].length; column++) {
        if (matrix[row][column] === 0) {
          matrix[row][0] = 0;
          matrix[0][column] = 0;
        }
      }
    }
    for (let row = 1; row < matrix.length; row++) {
      for (let column = 1; column < matrix[0].length; column++) {
        if (matrix[row][0] === 0 || matrix[0][column] === 0) {
          matrix[row][column] = 0;
        }
      }
    }
    if (firstColumn) {
      for (const row of matrix) {
        row[0] = 0;
      }
    }
    if (firstRow) {
      for (let column = 0; column < matrix[0].length; column++) {
        matrix[0][column] = 0;
      }
    }
  }
}
