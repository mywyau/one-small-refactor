class Solution:
    def countdown(self, start: int, step: int) -> list[int]:
        values = []
        current = start
        while current >= 0:
            values.append(current)
            current -= step
        return values
