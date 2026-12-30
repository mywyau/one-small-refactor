from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_sorts_in_place(self):
        solution = Solution()
        cases = [
            ("unsorted values", [4, 2, 5, 1], [1, 2, 4, 5]),
            ("duplicates and negative values", [3, -1, 3, 0, -1], [-1, -1, 0, 3, 3]),
            ("already sorted", [-4, -2, 0, 2, 4], [-4, -2, 0, 2, 4]),
            ("reverse order", [7, 6, 3, 1, -2, -5], [-5, -2, 1, 3, 6, 7]),
            ("all values equal", [9, 9, 9, 9], [9, 9, 9, 9]),
            ("single value", [-7], [-7]),
            ("empty input", [], []),
        ]
        for name, nums, expected in cases:
            with self.subTest(name=name):
                solution.selection_sort(nums)
                self.expect(expected, nums)
