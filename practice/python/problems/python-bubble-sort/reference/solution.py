class Solution:
    def bubble_sort(self, nums: list[int]) -> None:
        for end in range(len(nums) - 1, 0, -1):
            swapped = False
            for index in range(end):
                if nums[index] > nums[index + 1]:
                    nums[index], nums[index + 1] = nums[index + 1], nums[index]
                    swapped = True
            if not swapped:
                break
