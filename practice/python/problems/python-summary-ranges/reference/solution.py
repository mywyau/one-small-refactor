class Solution:
    def summary_ranges(self, nums: list[int]) -> list[str]:
        result = []
        start = 0
        while start < len(nums):
            end = start
            while end + 1 < len(nums) and int(nums[end + 1]) == int(nums[end]) + 1:
                end += 1
            value = str(nums[start])
            if end > start:
                value = value + '->' + str(nums[end])
            result.append(value)
            start = end + 1
        return result
