export class Solution {
  calcEquation(equations: string[][], values: number[], queries: string[][]): number[] {
    const indices: Map<string, number> = new Map<string, number>();
    const capacity: number = 2 * equations.length + 1;
    const edges: number[][] = Array.from({ length: capacity }, () => new Array<number>(capacity).fill(0.0));
    let nextIndex: number = 1;
    for (let index = 0; index < equations.length; index++) {
      const first: string = equations[index][0];
      const second: string = equations[index][1];
      if ((indices.get(first) ?? 0) === 0) {
        indices.set(first, nextIndex);
        nextIndex += 1;
      }
      if ((indices.get(second) ?? 0) === 0) {
        indices.set(second, nextIndex);
        nextIndex += 1;
      }
      const a: number = (indices.get(first) ?? 0);
      const b: number = (indices.get(second) ?? 0);
      edges[a][b] = values[index];
      edges[b][a] = 1.0 / values[index];
    }
    const result: number[] = new Array<number>(queries.length).fill(0.0);
    for (let index = 0; index < queries.length; index++) {
      const origin: number = (indices.get(queries[index][0]) ?? 0);
      const target: number = (indices.get(queries[index][1]) ?? 0);
      result[index] = -1.0;
      if (origin > 0 && target > 0) {
        const visited: boolean[] = new Array<boolean>(nextIndex).fill(false);
        result[index] = this.ratio(edges, visited, origin, target);
      }
    }
    return result;
  }

  private ratio(edges: number[][], visited: boolean[], current: number, target: number): number {
    if (current === target) {
      return 1.0;
    }
    visited[current] = true;
    for (let neighbour = 1; neighbour < visited.length; neighbour++) {
      if (!visited[neighbour] && edges[current][neighbour] > 0.0) {
        const remainder: number = this.ratio(edges, visited, neighbour, target);
        if (remainder > 0.0) {
          return edges[current][neighbour] * remainder;
        }
      }
    }
    return -1.0;
  }
}
