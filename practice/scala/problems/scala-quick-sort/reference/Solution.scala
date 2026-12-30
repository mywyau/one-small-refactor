class Solution:
  def quickSort(nums: Array[Int]): Unit =
    sortRange(nums, 0, nums.length - 1)

  private def sortRange(nums: Array[Int], start: Int, end: Int): Unit =
    var low = start
    var high = end
    while low < high do
      val pivot = nums(low + (high - low) / 2)
      var less = low
      var index = low
      var greater = high

      while index <= greater do
        if nums(index) < pivot then
          swap(nums, less, index)
          less += 1
          index += 1
        else if nums(index) > pivot then
          swap(nums, index, greater)
          greater -= 1
        else
          index += 1

      // Recurse into the smaller side to keep the call stack shallow.
      if less - low < high - greater then
        sortRange(nums, low, less - 1)
        low = greater + 1
      else
        sortRange(nums, greater + 1, high)
        high = less - 1

  private def swap(nums: Array[Int], left: Int, right: Int): Unit =
    val value = nums(left)
    nums(left) = nums(right)
    nums(right) = value
