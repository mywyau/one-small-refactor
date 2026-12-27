export class Solution {
  searchMatrix(matrix: number[][], target: number): boolean {
    if (matrix.length === 0 || matrix[0].length === 0) {
      return false;
    }
    const columns: number = matrix[0].length;
    let low: number = 0;
    let high: number = matrix.length * columns - 1;
    while (low <= high) {
      const mid: number = low + Math.trunc((high - low) / 2);
      const value: number = matrix[Math.trunc(mid / columns)][mid % columns];
      if (value === target) {
        return true;
      }
      if (value < target) {
        low = mid + 1;
      } else {
        high = mid - 1;
      }
    }
    return false;
  }
}
