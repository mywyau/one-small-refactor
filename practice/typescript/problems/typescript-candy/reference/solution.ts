export class Solution {
  candy(ratings: number[]): number {
    const minimums: number[] = new Array<number>(ratings.length).fill(0);
    for (let index = 0; index < ratings.length; index++) {
      minimums[index] = 1;
      if (index > 0 && ratings[index] > ratings[index - 1]) {
        minimums[index] = minimums[index - 1] + 1;
      }
    }
    let total: number = 0;
    for (let index = ratings.length - 1; index > -1; index--) {
      if (index + 1 < ratings.length && ratings[index] > ratings[index + 1]) {
        minimums[index] = Math.max(minimums[index], 1 + minimums[index + 1]);
      }
      total += minimums[index];
    }
    return total;
  }
}
