export class Solution {
  maxAreaOfIsland(grid: number[][]): number {
    if (grid.length === 0 || grid[0].length === 0) {
      return 0;
    }
    const visited: boolean[][] = Array.from({ length: grid.length }, () => new Array<boolean>(grid[0].length).fill(false));
    const rows: number[] = new Array<number>(grid.length * grid[0].length).fill(0);
    const columns: number[] = new Array<number>(rows.length).fill(0);
    const directions: number[] = [1, 0, -1, 0, 1];
    let largest: number = 0;
    for (let row = 0; row < grid.length; row++) {
      for (let column = 0; column < grid[0].length; column++) {
        if (grid[row][column] === 1 && !visited[row][column]) {
          largest = Math.max(largest, this.area(grid, visited, rows, columns, directions, row, column));
        }
      }
    }
    return largest;
  }

  private area(grid: number[][], visited: boolean[][], rows: number[], columns: number[], directions: number[], startRow: number, startColumn: number): number {
    visited[startRow][startColumn] = true;
    rows[0] = startRow;
    columns[0] = startColumn;
    let read: number = 0;
    let count: number = 1;
    while (read < count) {
      const row: number = rows[read];
      const column: number = columns[read];
      read += 1;
      for (let direction = 0; direction < 4; direction++) {
        const nextRow: number = row + directions[direction];
        const nextColumn: number = column + directions[direction + 1];
        if (nextRow >= 0 && nextRow < grid.length && nextColumn >= 0 && nextColumn < grid[0].length) {
          if (grid[nextRow][nextColumn] === 1 && !visited[nextRow][nextColumn]) {
            visited[nextRow][nextColumn] = true;
            rows[count] = nextRow;
            columns[count] = nextColumn;
            count += 1;
          }
        }
      }
    }
    return count;
  }
}
