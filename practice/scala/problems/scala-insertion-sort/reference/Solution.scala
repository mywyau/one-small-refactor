class Solution:
  def insertionSort(nums: Array[Int]): Unit =
    for index <- 1 until nums.length do
      val value = nums(index)
      var position = index
      while position > 0 && nums(position - 1) > value do
        nums(position) = nums(position - 1)
        position -= 1
      nums(position) = value
