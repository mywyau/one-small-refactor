export class Solution {
  combine(n: number, k: number): number[][] {
    return this.collect(n, k, 1, [], []);
  }

  private collect(n: number, remaining: number, start: number, path: number[], result: number[][]): number[][] {
    let output: number[][] = result;
    const current: number[] = path;
    if (remaining === 0) {
      output.push(current.slice());
      return output;
    }
    for (let value = start; value < n - remaining + 2; value++) {
      current.push(value);
      output = this.collect(n, remaining - 1, value + 1, current, output);
      current.pop();
    }
    return output;
  }
}
