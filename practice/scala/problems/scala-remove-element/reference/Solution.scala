class Solution {
  def removeElement(nums: Array[Int], target: Int): Int = {
    var written: Int = 0
    for (value <- nums) {
      if (value != target) {
        nums(written) = value
        written += 1
      }
    }
    return written
  }
}
