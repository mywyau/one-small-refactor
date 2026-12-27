export class Solution {
  solveNQueens(n: number): string[][] {
    const columns: number[] = new Array<number>(n).fill(0);
    return this.place(0, n, columns, 0, 0, 0, []);
  }

  private place(row: number, size: number, columns: number[], used: number, descending: number, ascending: number, resultInput: string[][]): string[][] {
    let result: string[][] = resultInput;
    if (row === size) {
      const board: string[] = [];
      for (const queen of columns) {
        const line: string[] = new Array<string>(size).fill('\0');
        for (let column = 0; column < size; column++) {
          line[column] = ".";
        }
        line[queen] = "Q";
        board.push(line.slice(0).join(""));
      }
      result.push(board);
      return result;
    }
    let available: number = (1 << size) - 1 & ~(used | descending | ascending);
    while (available !== 0) {
      const bit: number = available & -available;
      available ^= bit;
      let position: number = 0;
      while (1 << position !== bit) {
        position += 1;
      }
      columns[row] = position;
      result = this.place(row + 1, size, columns, used | bit, (descending | bit) << 1, (ascending | bit) >> 1, result);
    }
    return result;
  }
}
