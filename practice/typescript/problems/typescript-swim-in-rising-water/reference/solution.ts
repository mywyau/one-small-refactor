export class Solution {
  swimInWater(grid: number[][]): number {
    const last: number = grid.length - 1;
    let low: number = Math.max(grid[0][0], grid[last][last]);
    let high: number = low;
    for (const row of grid) {
      for (const height of row) {
        high = Math.max(high, height);
      }
    }
    while (low < high) {
      const level: number = low + Math.trunc((high - low) / 2);
      if (this.canReach(grid, level)) {
        high = level;
      } else {
        low = level + 1;
      }
    }
    return low;
  }

  private canReach(grid: number[][], level: number): boolean {
    const size: number = grid.length;
    const visited: boolean[][] = Array.from({ length: size }, () => new Array<boolean>(size).fill(false));
    visited[0][0] = true;
    const queue: number[] = new Array<number>(size * size).fill(0);
    const directions: number[] = [1, 0, -1, 0, 1];
    let read: number = 0;
    let next: number = 1;
    while (read < next) {
      const row: number = Math.trunc(queue[read] / size);
      const column: number = queue[read] % size;
      read += 1;
      if (row === size - 1 && column === size - 1) {
        return true;
      }
      for (let direction = 0; direction < 4; direction++) {
        const r: number = row + directions[direction];
        const c: number = column + directions[direction + 1];
        if (r >= 0 && r < size && c >= 0 && c < size && !visited[r][c] && grid[r][c] <= level) {
          visited[r][c] = true;
          queue[next] = r * size + c;
          next += 1;
        }
      }
    }
    return false;
  }
}
