export class Solution {
  findItinerary(tickets: string[][]): string[] {
    const destinations = new Map<string, string[]>();
    for (const [start, end] of tickets) {
      const outgoing = destinations.get(start);
      if (outgoing === undefined) {
        destinations.set(start, [end]);
      } else {
        outgoing.push(end);
      }
    }
    for (const outgoing of destinations.values()) {
      outgoing.sort().reverse();
    }

    const path = ["JFK"];
    const reversed: string[] = [];
    while (path.length > 0) {
      const airport = path[path.length - 1];
      const destination = destinations.get(airport)?.pop();
      if (destination === undefined) {
        reversed.push(path.pop()!);
      } else {
        path.push(destination);
      }
    }
    return reversed.reverse();
  }
}
