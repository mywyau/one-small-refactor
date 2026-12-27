export class Solution {
  findCheapestPrice(n: number, flights: number[][], src: number, dst: number, k: number): number {
    let costs: number[] = new Array<number>(n).fill(0);
    for (let airport = 0; airport < n; airport++) {
      costs[airport] = -1;
    }
    costs[src] = 0;
    for (let step = 0; step < k + 1; step++) {
      const next: number[] = costs.slice();
      for (const flight of flights) {
        const origin: number = flight[0];
        const destination: number = flight[1];
        if (costs[origin] >= 0) {
          const candidate: number = costs[origin] + flight[2];
          if (next[destination] === -1 || candidate < next[destination]) {
            next[destination] = candidate;
          }
        }
      }
      costs = next;
    }
    return costs[dst];
  }
}
