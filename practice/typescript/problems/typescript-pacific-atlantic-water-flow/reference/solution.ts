export class Solution {
  pacificAtlantic(heights: number[][]): number[][] {
    const result: number[][] = [];
    if (heights.length === 0 || heights[0].length === 0) {
      return result;
    }
    const pacific: boolean[][] = this.reachable(heights, false);
    const atlantic: boolean[][] = this.reachable(heights, true);
    for (let row = 0; row < heights.length; row++) {
      for (let column = 0; column < heights[0].length; column++) {
        if (pacific[row][column] && atlantic[row][column]) {
          const point: number[] = [];
          point.push(row);
          point.push(column);
          result.push(point);
        }
      }
    }
    return result;
  }

  private reachable(heights: number[][], fromBottomRight: boolean): boolean[][] {
    const rowCount: number = heights.length;
    const columnCount: number = heights[0].length;
    const reached: boolean[][] = Array.from({ length: rowCount }, () => new Array<boolean>(columnCount).fill(false));
    const queue: number[] = new Array<number>(rowCount * columnCount).fill(0);
    let read: number = 0;
    let next: number = 0;
    for (let row = 0; row < rowCount; row++) {
      let border: number = 0;
      if (fromBottomRight) {
        border = columnCount - 1;
      }
      queue[next] = row * columnCount + border;
      reached[row][border] = true;
      next += 1;
    }
    for (let column = 0; column < columnCount; column++) {
      let border: number = 0;
      if (fromBottomRight) {
        border = rowCount - 1;
      }
      if (!reached[border][column]) {
        reached[border][column] = true;
        queue[next] = border * columnCount + column;
        next += 1;
      }
    }
    const directions: number[] = [1, 0, -1, 0, 1];
    while (read < next) {
      const row: number = Math.trunc(queue[read] / columnCount);
      const column: number = queue[read] % columnCount;
      read += 1;
      for (let direction = 0; direction < 4; direction++) {
        const r: number = row + directions[direction];
        const c: number = column + directions[direction + 1];
        if (r >= 0 && r < rowCount && c >= 0 && c < columnCount) {
          if (!reached[r][c] && heights[r][c] >= heights[row][column]) {
            reached[r][c] = true;
            queue[next] = r * columnCount + c;
            next += 1;
          }
        }
      }
    }
    return reached;
  }
}
