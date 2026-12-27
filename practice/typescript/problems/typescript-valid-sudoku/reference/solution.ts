export class Solution {
  isValidSudoku(board: string[][]): boolean {
    const rows = new Array<number>(9).fill(0);
    const columns = new Array<number>(9).fill(0);
    const boxes = new Array<number>(9).fill(0);
    for (let row = 0; row < 9; row++) {
      for (let column = 0; column < 9; column++) {
        const digit = board[row][column];
        if (digit === ".") {
          continue;
        }
        const bit = 1 << (Number(digit) - 1);
        const box = Math.floor(row / 3) * 3 + Math.floor(column / 3);
        if (((rows[row] | columns[column] | boxes[box]) & bit) !== 0) {
          return false;
        }
        rows[row] |= bit;
        columns[column] |= bit;
        boxes[box] |= bit;
      }
    }
    return true;
  }
}
