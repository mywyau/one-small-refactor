export class Solution {
  hIndex(citations: number[]): number {
    const papers: number = citations.length;
    const counts: number[] = new Array<number>(papers + 1).fill(0);
    for (const value of citations) {
      counts[Math.min(value, papers)] += 1;
    }
    let atLeast: number = 0;
    for (let h = papers; h > -1; h--) {
      atLeast += counts[h];
      if (atLeast >= h) {
        return h;
      }
    }
    return 0;
  }
}
