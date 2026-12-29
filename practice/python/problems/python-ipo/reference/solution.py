class Solution:
    def find_maximized_capital(self, k: int, w: int, profits: list[int], capital: list[int]) -> int:
        projects = [[0] * 2 for _ in range(len(profits))]
        for index in range(len(profits)):
            projects[index][0] = capital[index]
            projects[index][1] = profits[index]
        projects.sort(key=lambda row: row[0], reverse=False)
        available = [[0] * 0 for _ in range(len(profits))]
        size = 0
        next = 0
        balance = w
        for step in range(k):
            while next < len(projects) and projects[next][0] <= balance:
                self.heap_push(available, size, [-projects[next][1]])
                size += 1
                next += 1
            if size == 0:
                return balance
            choice = self.heap_pop(available, size)
            balance -= choice[0]
            size -= 1
        return balance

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
