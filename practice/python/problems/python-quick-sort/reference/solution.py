class Solution:
    def quick_sort(self, nums: list[int]) -> None:
        def sort_range(low: int, high: int) -> None:
            while low < high:
                pivot = nums[low + (high - low) // 2]
                less = low
                index = low
                greater = high

                while index <= greater:
                    if nums[index] < pivot:
                        nums[less], nums[index] = nums[index], nums[less]
                        less += 1
                        index += 1
                    elif nums[index] > pivot:
                        nums[index], nums[greater] = nums[greater], nums[index]
                        greater -= 1
                    else:
                        index += 1

                # Recurse into the smaller side to keep the call stack shallow.
                if less - low < high - greater:
                    sort_range(low, less - 1)
                    low = greater + 1
                else:
                    sort_range(greater + 1, high)
                    high = less - 1

        sort_range(0, len(nums) - 1)
