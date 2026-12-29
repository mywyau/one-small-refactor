class Solution {
  def removeDuplicates(nums: Array[Int]): Int = {
    var written: Int = 0
    for (value <- nums) {
      if (written < 2 || value != nums(written - 2)) {
        nums(written) = value
        written += 1
      }
    }
    return written
  }
}
