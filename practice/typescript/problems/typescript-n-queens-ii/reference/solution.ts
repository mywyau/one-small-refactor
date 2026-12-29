export class Solution {
  totalNQueens(n: number): number {
    return this.countPlacements((1 << n) - 1, 0, 0, 0);
  }

  private countPlacements(full: number, used: number, down: number, up: number): number {
    if (used === full) {
      return 1;
    }
    let available: number = full & ~(used | down | up);
    let result: number = 0;
    while (available !== 0) {
      const chosen: number = available & -available;
      available ^= chosen;
      result += this.countPlacements(full, used | chosen, (down | chosen) << 1, (up | chosen) >> 1);
    }
    return result;
  }
}
