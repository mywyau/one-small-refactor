class Solution:
    def max_subarray_sum_circular(self, nums: list[int]) -> int:
        maxEnding = nums[0]
        minEnding = nums[0]
        largest = nums[0]
        smallest = nums[0]
        total = nums[0]
        for index in range(1, len(nums)):
            value = nums[index]
            maxEnding = max(value, maxEnding + value)
            minEnding = min(value, minEnding + value)
            largest = max(largest, maxEnding)
            smallest = min(smallest, minEnding)
            total += value
        if largest <= 0:
            return largest
        return max(largest, total - smallest)
