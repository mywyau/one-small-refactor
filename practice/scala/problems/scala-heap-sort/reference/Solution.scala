class Solution:
  def heapSort(nums: Array[Int]): Unit =
    for root <- (nums.length / 2 - 1) to 0 by -1 do
      siftDown(nums, root, nums.length)

    for end <- (nums.length - 1) until 0 by -1 do
      swap(nums, 0, end)
      siftDown(nums, 0, end)

  private def siftDown(nums: Array[Int], start: Int, size: Int): Unit =
    var root = start
    while root < size / 2 do
      var child = root * 2 + 1
      if child + 1 < size && nums(child + 1) > nums(child) then child += 1
      if nums(root) >= nums(child) then return
      swap(nums, root, child)
      root = child

  private def swap(nums: Array[Int], left: Int, right: Int): Unit =
    val value = nums(left)
    nums(left) = nums(right)
    nums(right) = value
