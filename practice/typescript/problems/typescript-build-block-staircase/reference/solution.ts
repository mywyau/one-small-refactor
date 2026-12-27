export class Solution {
  completeRows(blocks: number): number {
    let rows = 0;
    let nextRow = 1;
    while (blocks >= nextRow) {
      blocks -= nextRow;
      rows++;
      nextRow++;
    }
    return rows;
  }
}
