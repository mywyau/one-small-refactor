from random import choice


class RandomizedSet:
    def __init__(self) -> None:
        self.values: list[int] = []
        self.indices: dict[int, int] = {}

    def insert(self, value: int) -> bool:
        if value in self.indices:
            return False
        self.indices[value] = len(self.values)
        self.values.append(value)
        return True

    def remove(self, value: int) -> bool:
        index = self.indices.pop(value, None)
        if index is None:
            return False
        last = self.values.pop()
        if index < len(self.values):
            self.values[index] = last
            self.indices[last] = index
        return True

    def get_random(self) -> int:
        return choice(self.values)
