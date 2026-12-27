export class Solution {
  trap(height: number[]): number {
    let left: number = 0;
    let right: number = height.length - 1;
    let leftMax: number = 0;
    let rightMax: number = 0;
    let water: number = 0;
    while (left <= right) {
      if (leftMax <= rightMax) {
        leftMax = Math.max(leftMax, height[left]);
        water += leftMax - height[left];
        left += 1;
      } else {
        rightMax = Math.max(rightMax, height[right]);
        water += rightMax - height[right];
        right -= 1;
      }
    }
    return water;
  }
}
