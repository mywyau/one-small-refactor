export class Solution {
  spiralOrder(matrix: number[][]): number[] {
    const result: number[] = [];
    if (matrix.length === 0) {
      return result;
    }
    let top: number = 0;
    let bottom: number = matrix.length - 1;
    let left: number = 0;
    let right: number = matrix[0].length - 1;
    while (left <= right && top <= bottom) {
      for (let column = left; column < right + 1; column++) {
        result.push(matrix[top][column]);
      }
      top += 1;
      for (let row = top; row < bottom + 1; row++) {
        result.push(matrix[row][right]);
      }
      right -= 1;
      if (top <= bottom) {
        for (let column = right; column > left - 1; column--) {
          result.push(matrix[bottom][column]);
        }
        bottom -= 1;
      }
      if (left <= right) {
        for (let row = bottom; row > top - 1; row--) {
          result.push(matrix[row][left]);
        }
        left += 1;
      }
    }
    return result;
  }
}
