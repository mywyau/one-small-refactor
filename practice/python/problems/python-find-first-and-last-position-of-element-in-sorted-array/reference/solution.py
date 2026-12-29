class Solution:
    def search_range(self, nums: list[int], target: int) -> list[int]:
        first = self.boundary(nums, target, False)
        if first == len(nums) or nums[first] != target:
            return [-1, -1]
        return [first, self.boundary(nums, target, True) - 1]

    def boundary(self, nums: list[int], target: int, afterEqual: bool) -> int:
        left = 0
        right = len(nums)
        while left < right:
            middle = left + (right - left) // 2
            if nums[middle] < target or (afterEqual and nums[middle] == target):
                left = middle + 1
            else:
                right = middle
        return left
