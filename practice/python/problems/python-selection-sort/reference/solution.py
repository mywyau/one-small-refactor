class Solution:
    def selection_sort(self, nums: list[int]) -> None:
        for start in range(len(nums) - 1):
            minimum = start
            for index in range(start + 1, len(nums)):
                if nums[index] < nums[minimum]:
                    minimum = index
            if minimum != start:
                nums[start], nums[minimum] = nums[minimum], nums[start]
