class Solution:
    def remove_duplicates(self, nums: list[int]) -> int:
        written = 0
        for value in nums:
            if written < 2 or value != nums[written - 2]:
                nums[written] = value
                written += 1
        return written
