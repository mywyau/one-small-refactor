export class Solution {
  maxArea(height: number[]): number {
    let left: number = 0;
    let right: number = height.length - 1;
    let best: number = 0;
    while (left < right) {
      const area: number = (right - left) * Math.min(height[left], height[right]);
      best = Math.max(best, area);
      if (height[left] <= height[right]) {
        left += 1;
      } else {
        right -= 1;
      }
    }
    return best;
  }
}
