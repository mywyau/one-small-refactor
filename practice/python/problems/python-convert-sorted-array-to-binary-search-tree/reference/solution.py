from models import TreeNode


class Solution:
    def sorted_array_to_bst(self, nums: list[int]) -> TreeNode | None:
        return self.build(nums, 0, len(nums))

    def build(self, nums: list[int], start: int, end: int) -> TreeNode | None:
        if start >= end:
            return None
        middle = start + (end - start) // 2
        return TreeNode(nums[middle], self.build(nums, start, middle), self.build(nums, middle + 1, end))
