class Solution {
  def sortedArrayToBST(nums: Array[Int]): TreeNode = {
    return build(nums, 0, nums.length)
  }

  private def build(nums: Array[Int], start: Int, end: Int): TreeNode = {
    if (start >= end) {
      return null
    }
    val middle: Int = start + (end - start) / 2
    return new TreeNode(nums(middle), build(nums, start, middle), build(nums, middle + 1, end))
  }
}
