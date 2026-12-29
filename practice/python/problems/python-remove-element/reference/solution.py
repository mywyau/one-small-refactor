class Solution:
    def remove_element(self, nums: list[int], target: int) -> int:
        written = 0
        for value in nums:
            if value != target:
                nums[written] = value
                written += 1
        return written
