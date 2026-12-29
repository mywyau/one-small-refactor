export class Solution {
  gameOfLife(board: number[][]): void {
    for (let row = 0; row < board.length; row++) {
      for (let col = 0; col < board[row].length; col++) {
        let neighbours: number = 0;
        for (let dr = -1; dr < 2; dr++) {
          for (let dc = -1; dc < 2; dc++) {
            const r: number = row + dr;
            const c: number = col + dc;
            if ((dr !== 0 || dc !== 0) && r >= 0 && r < board.length && c >= 0 && c < board[r].length) {
              neighbours += board[r][c] & 1;
            }
          }
        }
        if (neighbours === 3 || neighbours === 2 && board[row][col] === 1) {
          board[row][col] |= 2;
        }
      }
    }
    for (const row of board) {
      for (let col = 0; col < row.length; col++) {
        row[col] >>= 1;
      }
    }
  }
}
