class Solution:
    def single_number(self, nums: list[int]) -> int:
        once = 0
        twice = 0
        for value in nums:
            once = (once ^ value) & ~twice
            twice = (twice ^ value) & ~once
        return once
