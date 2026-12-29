class Solution:
    def rotate(self, nums: list[int], k: int) -> None:
        if len(nums) == 0:
            return
        shift = k % len(nums)
        self.reverse_range(nums, 0, len(nums) - 1)
        self.reverse_range(nums, 0, shift - 1)
        self.reverse_range(nums, shift, len(nums) - 1)

    def reverse_range(self, nums: list[int], start: int, end: int) -> None:
        left = start
        right = end
        while left < right:
            value = nums[left]
            nums[left] = nums[right]
            nums[right] = value
            left += 1
            right -= 1
