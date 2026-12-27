export class Solution {
  minDistance(word1: string, word2: string): number {
    const costs: number[] = new Array<number>(word2.length + 1).fill(0);
    for (let j = 0; j < costs.length; j++) {
      costs[j] = j;
    }
    for (let i = 1; i < word1.length + 1; i++) {
      let diagonal: number = costs[0];
      costs[0] = i;
      for (let j = 1; j < word2.length + 1; j++) {
        const above: number = costs[j];
        if (word1[i - 1] === word2[j - 1]) {
          costs[j] = diagonal;
        } else {
          costs[j] = 1 + Math.min(diagonal, Math.min(above, costs[j - 1]));
        }
        diagonal = above;
      }
    }
    return costs[word2.length];
  }
}
