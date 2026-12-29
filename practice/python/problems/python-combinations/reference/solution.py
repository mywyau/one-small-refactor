class Solution:
    def combine(self, n: int, k: int) -> list[list[int]]:
        return self.collect(n, k, 1, [], [])

    def collect(self, n: int, remaining: int, start: int, path: list[int], result: list[list[int]]) -> list[list[int]]:
        output = result
        current = path
        if remaining == 0:
            output.append(current.copy())
            return output
        for value in range(start, n - remaining + 2):
            current.append(value)
            output = self.collect(n, remaining - 1, value + 1, current, output)
            current.pop()
        return output
