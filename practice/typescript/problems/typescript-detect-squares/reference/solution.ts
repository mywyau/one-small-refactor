export class DetectSquares {
  private readonly columns = new Map<number, Map<number, number>>();

  add([x, y]: number[]): void {
    let column = this.columns.get(x);
    if (column === undefined) {
      column = new Map<number, number>();
      this.columns.set(x, column);
    }
    column.set(y, (column.get(y) ?? 0) + 1);
  }

  count([x, y]: number[]): number {
    let result = 0;
    for (const [otherY, frequency] of this.columns.get(x) ?? []) {
      const side = otherY - y;
      if (side !== 0) {
        result += frequency * (this.oppositeCorners(x + side, y, otherY) + this.oppositeCorners(x - side, y, otherY));
      }
    }
    return result;
  }

  private oppositeCorners(x: number, y: number, otherY: number): number {
    const column = this.columns.get(x);
    return (column?.get(y) ?? 0) * (column?.get(otherY) ?? 0);
  }
}
