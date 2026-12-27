export class Solution {
  countArrangements(size: number, blocked: number[][]): number {
    const blockedColumns: number[] = new Array<number>(size).fill(0);
    for (const square of blocked) {
      blockedColumns[square[0]] |= 1 << square[1];
    }
    return this.place(0, 0, 0, 0, (1 << size) - 1, blockedColumns);
  }

  private place(row: number, used: number, descending: number, ascending: number, full: number, blocked: number[]): number {
    if (row === blocked.length) {
      return 1;
    }
    let choices: number = full & ~(used | descending | ascending | blocked[row]);
    let total: number = 0;
    while (choices !== 0) {
      const column: number = choices & -choices;
      choices ^= column;
      total += this.place(row + 1, used | column, (descending | column) << 1, (ascending | column) >> 1, full, blocked);
    }
    return total;
  }
}
