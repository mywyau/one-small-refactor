export class Solution {
  maximalSquare(matrix: string[][]): number {
    let best: number = 0;
    const sizes: number[] = new Array<number>(matrix[0].length + 1).fill(0);
    for (const row of matrix) {
      let diagonal: number = 0;
      for (let col = 1; col < sizes.length; col++) {
        const above: number = sizes[col];
        if (row[col - 1] === "1") {
          sizes[col] = 1 + Math.min(diagonal, Math.min(above, sizes[col - 1]));
        } else {
          sizes[col] = 0;
        }
        best = Math.max(best, sizes[col]);
        diagonal = above;
      }
    }
    return best * best;
  }
}
