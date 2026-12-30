class Solution:
    def insertion_sort(self, nums: list[int]) -> None:
        for index in range(1, len(nums)):
            value = nums[index]
            position = index
            while position > 0 and nums[position - 1] > value:
                nums[position] = nums[position - 1]
                position -= 1
            nums[position] = value
