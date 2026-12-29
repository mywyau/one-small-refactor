class Solution:
    def min_sub_array_len(self, target: int, nums: list[int]) -> int:
        best = len(nums) + 1
        left = 0
        total = 0
        for right in range(len(nums)):
            total += nums[right]
            while total >= target:
                best = min(best, right - left + 1)
                total -= nums[left]
                left += 1
        if best > len(nums):
            return 0
        return best
