class Solution {
  def canJump(nums: Array[Int]): Boolean = {
    var furthest: Int = 0
    locally {
      var index = 0
      while (index < nums.length) {
        if (index > furthest) {
          return false
        }
        furthest = math.max(furthest, index + nums(index))
        index += 1
      }
    }
    return true
  }
}
