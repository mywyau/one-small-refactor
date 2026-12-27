class Solution {
  def jump(nums: Array[Int]): Int = {
    var jumps: Int = 0
    var boundary: Int = 0
    var furthest: Int = 0
    locally {
      var index = 0
      while (index < nums.length - 1) {
        furthest = math.max(furthest, index + nums(index))
        if (index == boundary) {
          jumps += 1
          boundary = furthest
        }
        index += 1
      }
    }
    return jumps
  }
}
