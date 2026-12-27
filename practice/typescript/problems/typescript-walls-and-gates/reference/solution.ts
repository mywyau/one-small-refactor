export class Solution {
  wallsAndGates(rooms: number[][]): void {
    if (rooms.length === 0 || rooms[0].length === 0) {
      return;
    }
    const rows: number = rooms.length;
    const columns: number = rooms[0].length;
    const queue: number[] = new Array<number>(rows * columns).fill(0);
    let read: number = 0;
    let next: number = 0;
    for (let row = 0; row < rows; row++) {
      for (let column = 0; column < columns; column++) {
        if (rooms[row][column] === 0) {
          queue[next] = row * columns + column;
          next += 1;
        }
      }
    }
    const directions: number[] = [1, 0, -1, 0, 1];
    while (read < next) {
      const row: number = Math.trunc(queue[read] / columns);
      const column: number = queue[read] % columns;
      read += 1;
      for (let direction = 0; direction < 4; direction++) {
        const r: number = row + directions[direction];
        const c: number = column + directions[direction + 1];
        if (r >= 0 && r < rows && c >= 0 && c < columns && rooms[r][c] === 2147483647) {
          rooms[r][c] = rooms[row][column] + 1;
          queue[next] = r * columns + c;
          next += 1;
        }
      }
    }
  }
}
