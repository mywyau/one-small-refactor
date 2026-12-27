export class Solution {
  exist(board: string[][], word: string): boolean {
    if (word.length === 0) {
      return true;
    }
    if (board.length === 0 || board[0].length === 0) {
      return false;
    }
    const visited: boolean[][] = Array.from({ length: board.length }, () => new Array<boolean>(board[0].length).fill(false));
    for (let row = 0; row < board.length; row++) {
      for (let column = 0; column < board[0].length; column++) {
        if (this.search(board, visited, word, row, column, 0)) {
          return true;
        }
      }
    }
    return false;
  }

  private search(board: string[][], visited: boolean[][], word: string, row: number, column: number, index: number): boolean {
    if (row < 0 || row >= board.length || column < 0 || column >= board[0].length) {
      return false;
    }
    if (visited[row][column] || board[row][column] !== word[index]) {
      return false;
    }
    if (index + 1 === word.length) {
      return true;
    }
    visited[row][column] = true;
    const found: boolean = this.search(board, visited, word, row + 1, column, index + 1) || this.search(board, visited, word, row - 1, column, index + 1) || this.search(board, visited, word, row, column + 1, index + 1) || this.search(board, visited, word, row, column - 1, index + 1);
    visited[row][column] = false;
    return found;
  }
}
