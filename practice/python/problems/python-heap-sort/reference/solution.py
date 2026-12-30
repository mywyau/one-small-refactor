class Solution:
    def heap_sort(self, nums: list[int]) -> None:
        def sift_down(root: int, size: int) -> None:
            while root < size // 2:
                child = root * 2 + 1
                if child + 1 < size and nums[child + 1] > nums[child]:
                    child += 1
                if nums[root] >= nums[child]:
                    return
                nums[root], nums[child] = nums[child], nums[root]
                root = child

        for root in range(len(nums) // 2 - 1, -1, -1):
            sift_down(root, len(nums))
        for end in range(len(nums) - 1, 0, -1):
            nums[0], nums[end] = nums[end], nums[0]
            sift_down(0, end)
