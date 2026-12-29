export class Solution {
  snakesAndLadders(board: number[][]): number {
    const size: number = board.length;
    const finish: number = size * size;
    const queue: number[] = new Array<number>(finish).fill(0);
    const distance: number[] = new Array<number>(finish + 1).fill(0);
    distance[1] = 1;
    queue[0] = 1;
    let read: number = 0;
    let end: number = 1;
    while (read < end) {
      const square: number = queue[read];
      read += 1;
      if (square === finish) {
        return distance[square] - 1;
      }
      for (let landing = square + 1; landing < Math.min(square + 6, finish) + 1; landing++) {
        const offset: number = Math.trunc((landing - 1) / size);
        let column: number = (landing - 1) % size;
        if (offset % 2 === 1) {
          column = size - 1 - column;
        }
        let destination: number = board[size - 1 - offset][column];
        if (destination === -1) {
          destination = landing;
        }
        if (distance[destination] === 0) {
          distance[destination] = distance[square] + 1;
          queue[end] = destination;
          end += 1;
        }
      }
    }
    return -1;
  }
}
