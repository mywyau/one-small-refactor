export class Solution {
  orangesRotting(grid: number[][]): number {
    if (grid.length === 0 || grid[0].length === 0) {
      return 0;
    }
    const rows: number = grid.length;
    const columns: number = grid[0].length;
    const queue: number[] = new Array<number>(rows * columns).fill(0);
    const distances: number[] = new Array<number>(queue.length).fill(0);
    let read: number = 0;
    let next: number = 0;
    let fresh: number = 0;
    let minutes: number = 0;
    for (let row = 0; row < rows; row++) {
      for (let column = 0; column < columns; column++) {
        if (grid[row][column] === 1) {
          fresh += 1;
        } else if (grid[row][column] === 2) {
          queue[next] = row * columns + column;
          next += 1;
        }
      }
    }
    const directions: number[] = [1, 0, -1, 0, 1];
    while (read < next) {
      const row: number = Math.trunc(queue[read] / columns);
      const column: number = queue[read] % columns;
      const distance: number = distances[read];
      read += 1;
      for (let direction = 0; direction < 4; direction++) {
        const r: number = row + directions[direction];
        const c: number = column + directions[direction + 1];
        if (r >= 0 && r < rows && c >= 0 && c < columns && grid[r][c] === 1) {
          grid[r][c] = 2;
          fresh -= 1;
          queue[next] = r * columns + c;
          distances[next] = distance + 1;
          minutes = distance + 1;
          next += 1;
        }
      }
    }
    if (fresh > 0) {
      return -1;
    }
    return minutes;
  }
}
