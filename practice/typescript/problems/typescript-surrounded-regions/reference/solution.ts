export class Solution {
  solve(board: string[][]): void {
    if (board.length === 0 || board[0].length === 0) {
      return;
    }
    const rows: number = board.length;
    const columns: number = board[0].length;
    const queue: number[] = new Array<number>(rows * columns).fill(0);
    let read: number = 0;
    let next: number = 0;
    for (let r = 0; r < rows; r++) {
      for (let c = 0; c < columns; c++) {
        if ((r === 0 || r === rows - 1 || c === 0 || c === columns - 1) && board[r][c] === "O") {
          board[r][c] = "#";
          queue[next] = r * columns + c;
          next += 1;
        }
      }
    }
    const directions: number[] = [1, 0, -1, 0, 1];
    while (read < next) {
      const row: number = Math.trunc(queue[read] / columns);
      const column: number = queue[read] % columns;
      read += 1;
      for (let direction = 0; direction < 4; direction++) {
        const r: number = row + directions[direction];
        const c: number = column + directions[direction + 1];
        if (r >= 0 && r < rows && c >= 0 && c < columns && board[r][c] === "O") {
          board[r][c] = "#";
          queue[next] = r * columns + c;
          next += 1;
        }
      }
    }
    for (let r = 0; r < rows; r++) {
      for (let c = 0; c < columns; c++) {
        if (board[r][c] === "O") {
          board[r][c] = "X";
        } else if (board[r][c] === "#") {
          board[r][c] = "O";
        }
      }
    }
  }
}
