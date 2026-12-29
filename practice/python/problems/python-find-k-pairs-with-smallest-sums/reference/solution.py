class Solution:
    def k_smallest_pairs(self, nums1: list[int], nums2: list[int], k: int) -> list[list[int]]:
        result = []
        if len(nums2) == 0 or k == 0:
            return result
        rows = min(k, len(nums1))
        heap = [[0] * 0 for _ in range(rows)]
        size = 0
        for index in range(rows):
            sumValue = int(nums1[index]) + int(nums2[0])
            self.heap_push(heap, size, [sumValue, int(index), 0])
            size += 1
        while size > 0 and len(result) < k:
            entry = self.heap_pop(heap, size)
            size -= 1
            row = int(entry[1])
            col = int(entry[2])
            result.append([nums1[row], nums2[col]])
            if col + 1 < len(nums2):
                sumValue = int(nums1[row]) + int(nums2[col + 1])
                self.heap_push(heap, size, [sumValue, int(row), int(col + 1)])
                size += 1
        return result

    def heap_push(self, heap: list[list[int]], size: int, entry: list[int]) -> None:
        index = size
        while index > 0:
            parent = (index - 1) // 2
            if heap[parent][0] <= entry[0]:
                heap[index] = entry
                return
            heap[index] = heap[parent]
            index = parent
        heap[0] = entry

    def heap_pop(self, heap: list[list[int]], size: int) -> list[int]:
        smallest = heap[0]
        last = heap[size - 1]
        remaining = size - 1
        index = 0
        child = 1
        while child < remaining:
            if child + 1 < remaining and heap[child + 1][0] < heap[child][0]:
                child += 1
            if last[0] <= heap[child][0]:
                heap[index] = last
                return smallest
            heap[index] = heap[child]
            index = child
            child = 2 * index + 1
        heap[index] = last
        return smallest
