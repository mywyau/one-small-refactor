class Solution:
    def total_n_queens(self, n: int) -> int:
        return self.count_placements((1 << n) - 1, 0, 0, 0)

    def count_placements(self, full: int, used: int, down: int, up: int) -> int:
        if used == full:
            return 1
        available = full & ~(used | down | up)
        result = 0
        while available != 0:
            chosen = available & -available
            available ^= chosen
            result += self.count_placements(full, used | chosen, (down | chosen) << 1, (up | chosen) >> 1)
        return result
