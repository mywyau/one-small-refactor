export class Solution {
  kthManagers(parents: number[], queries: number[][]): number[] {
    const jumps: number[][] = Array.from({ length: 30 }, () => new Array<number>(parents.length).fill(0));
    for (let employee = 0; employee < parents.length; employee++) {
      jumps[0][employee] = parents[employee];
    }
    for (let bit = 1; bit < jumps.length; bit++) {
      for (let employee = 0; employee < parents.length; employee++) {
        const middle: number = jumps[bit - 1][employee];
        jumps[bit][employee] = -1;
        if (middle !== -1) {
          jumps[bit][employee] = jumps[bit - 1][middle];
        }
      }
    }
    const results: number[] = new Array<number>(queries.length).fill(0);
    for (let index = 0; index < queries.length; index++) {
      let employee: number = queries[index][0];
      let levels: number = queries[index][1];
      let bit: number = 0;
      while (levels > 0 && employee !== -1) {
        if ((levels & 1) !== 0) {
          employee = jumps[bit][employee];
        }
        levels = levels >> 1;
        bit += 1;
      }
      results[index] = employee;
    }
    return results;
  }
}
