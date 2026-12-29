export class Solution {
  minMutation(startGene: string, endGene: string, bank: string[]): number {
    if (startGene === endGene) {
      return 0;
    }
    const queue: string[] = new Array<string>(bank.length + 1).fill("");
    const distances: number[] = new Array<number>(bank.length + 1).fill(0);
    const used: boolean[] = new Array<boolean>(bank.length).fill(false);
    queue[0] = startGene;
    let read: number = 0;
    let end: number = 1;
    while (read < end) {
      const gene: string = queue[read];
      const distance: number = distances[read];
      read += 1;
      for (let index = 0; index < bank.length; index++) {
        if (!used[index] && this.adjacent(gene, bank[index])) {
          if (bank[index] === endGene) {
            return distance + 1;
          }
          used[index] = true;
          queue[end] = bank[index];
          distances[end] = distance + 1;
          end += 1;
        }
      }
    }
    return -1;
  }

  private adjacent(a: string, b: string): boolean {
    let changes: number = 0;
    for (let index = 0; index < a.length; index++) {
      if (a[index] !== b[index]) {
        changes += 1;
      }
    }
    return changes === 1;
  }
}
