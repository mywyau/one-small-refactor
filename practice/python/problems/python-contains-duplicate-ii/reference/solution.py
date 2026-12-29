class Solution:
    def contains_nearby_duplicate(self, nums: list[int], k: int) -> bool:
        positions = {}
        for index in range(len(nums)):
            previous = positions.get(nums[index], 0)
            if previous > 0 and index + 1 - previous <= k:
                return True
            positions[nums[index]] = index + 1
        return False
