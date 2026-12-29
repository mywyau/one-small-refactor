class Solution:
    def remove_duplicates(self, nums: list[int]) -> int:
        written = 0
        for value in nums:
            if written == 0 or value != nums[written - 1]:
                nums[written] = value
                written += 1
        return written
