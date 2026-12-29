from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.any_order([[1, 2], [1, 4], [5, 2]], solution.k_smallest_pairs([1, 5, 9], [2, 4, 10], 3))
        self.any_order([[1, 0], [1, 0]], solution.k_smallest_pairs([1, 1, 2], [0, 3], 2))
        self.any_order([[-2, -1], [-2, 3], [2, -1], [2, 3]], solution.k_smallest_pairs([-2, 2], [-1, 3], 4))
