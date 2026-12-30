class Solution:
  def selectionSort(nums: Array[Int]): Unit =
    for start <- 0 until (nums.length - 1) do
      var minimum = start
      for index <- (start + 1) until nums.length do
        if nums(index) < nums(minimum) then minimum = index
      if minimum != start then
        val value = nums(start)
        nums(start) = nums(minimum)
        nums(minimum) = value
