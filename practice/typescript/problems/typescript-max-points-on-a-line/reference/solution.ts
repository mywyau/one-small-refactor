export class Solution {
  maxPoints(points: number[][]): number {
    let best: number = 0;
    for (let anchor = 0; anchor < points.length; anchor++) {
      const slopes: Map<string, number> = new Map<string, number>();
      best = Math.max(best, 1);
      for (let index = anchor + 1; index < points.length; index++) {
        let dx: number = points[index][0] - points[anchor][0];
        let dy: number = points[index][1] - points[anchor][1];
        const divisor: number = this.gcd(Math.abs(dx), Math.abs(dy));
        dx = Math.trunc(dx / divisor);
        dy = Math.trunc(dy / divisor);
        if (dx < 0 || dx === 0 && dy < 0) {
          dx = -dx;
          dy = -dy;
        }
        const key: string = String(dx) + ":" + String(dy);
        const count: number = (slopes.get(key) ?? 0) + 1;
        slopes.set(key, count);
        best = Math.max(best, count + 1);
      }
    }
    return best;
  }

  private gcd(a: number, b: number): number {
    let first: number = a;
    let second: number = b;
    while (second !== 0) {
      const remainder: number = first % second;
      first = second;
      second = remainder;
    }
    return first;
  }
}
