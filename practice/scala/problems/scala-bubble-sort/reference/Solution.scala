class Solution:
  def bubbleSort(nums: Array[Int]): Unit =
    var end = nums.length - 1
    var swapped = true
    while end > 0 && swapped do
      swapped = false
      for index <- 0 until end do
        if nums(index) > nums(index + 1) then
          val value = nums(index)
          nums(index) = nums(index + 1)
          nums(index + 1) = value
          swapped = true
      end -= 1
