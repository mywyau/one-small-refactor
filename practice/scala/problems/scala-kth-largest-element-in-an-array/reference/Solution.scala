class Solution {
  def findKthLargest(nums: Array[Int], k: Int): Int = {
    val sortedValues: Array[Int] = nums.clone()
    scala.util.Sorting.quickSort(sortedValues)
    return sortedValues(sortedValues.length - k)
  }
}
