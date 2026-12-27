class Solution {
  def trap(height: Array[Int]): Int = {
    var left: Int = 0
    var right: Int = height.length - 1
    var leftMax: Int = 0
    var rightMax: Int = 0
    var water: Int = 0
    while (left <= right) {
      if (leftMax <= rightMax) {
        leftMax = math.max(leftMax, height(left))
        water += leftMax - height(left)
        left += 1
      } else {
        rightMax = math.max(rightMax, height(right))
        water += rightMax - height(right)
        right -= 1
      }
    }
    return water
  }
}
