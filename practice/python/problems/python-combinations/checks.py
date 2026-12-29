from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.any_order([[1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]], solution.combine(4, 2))
        self.any_order([[1, 2, 3]], solution.combine(3, 3))
        self.any_order([[1], [2], [3]], solution.combine(3, 1))
