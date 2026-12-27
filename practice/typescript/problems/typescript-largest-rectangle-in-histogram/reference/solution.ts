export class Solution {
  largestRectangleArea(heights: number[]): number {
    const stack: number[] = new Array<number>(heights.length).fill(0);
    let size: number = 0;
    let best: number = 0;
    for (let right = 0; right < heights.length + 1; right++) {
      let current: number = 0;
      if (right < heights.length) {
        current = heights[right];
      }
      while (size > 0 && heights[stack[size - 1]] > current) {
        size -= 1;
        const height: number = heights[stack[size]];
        let left: number = -1;
        if (size > 0) {
          left = stack[size - 1];
        }
        best = Math.max(best, height * (right - left - 1));
      }
      if (right < heights.length) {
        stack[size] = right;
        size += 1;
      }
    }
    return best;
  }
}
