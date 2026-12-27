export class Solution {
  countMutualGroups(locations: number, roads: number[][]): number {
    const outgoing: number[][] = this.edges(locations, roads, 0, 1);
    const incoming: number[][] = this.edges(locations, roads, 1, 0);
    const done: boolean[] = new Array<boolean>(locations).fill(false);
    const order: number[] = new Array<number>(locations).fill(0);
    const count: number[] = new Array<number>(1).fill(0);
    for (let location = 0; location < locations; location++) {
      this.finish(location, outgoing, done, order, count);
    }
    const visited: boolean[] = new Array<boolean>(locations).fill(false);
    let groups: number = 0;
    for (let index = locations - 1; index > -1; index--) {
      const entry: number = order[index];
      if (!visited[entry]) {
        groups += 1;
        this.visit(entry, incoming, visited);
      }
    }
    return groups;
  }

  private edges(locations: number, roads: number[][], origin: number, destination: number): number[][] {
    const counts: number[] = new Array<number>(locations).fill(0);
    for (const road of roads) {
      counts[road[origin]] += 1;
    }
    const adjacent: number[][] = Array.from({ length: locations }, () => new Array<number>(0).fill(0));
    for (let location = 0; location < locations; location++) {
      adjacent[location] = new Array<number>(counts[location]).fill(0);
      counts[location] = 0;
    }
    for (const road of roads) {
      const location: number = road[origin];
      adjacent[location][counts[location]] = road[destination];
      counts[location] += 1;
    }
    return adjacent;
  }

  private finish(location: number, adjacent: number[][], seen: boolean[], order: number[], count: number[]): void {
    if (seen[location]) {
      return;
    }
    seen[location] = true;
    for (const neighbour of adjacent[location]) {
      this.finish(neighbour, adjacent, seen, order, count);
    }
    order[count[0]] = location;
    count[0] += 1;
  }

  private visit(location: number, adjacent: number[][], seen: boolean[]): void {
    if (seen[location]) {
      return;
    }
    seen[location] = true;
    for (const neighbour of adjacent[location]) {
      this.visit(neighbour, adjacent, seen);
    }
  }
}
