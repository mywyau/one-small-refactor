from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(6, solution.minimum_total([[3], [2, 6], [8, -1, 4], [7, 2, 5, 1]]))
        self.expect(-9, solution.minimum_total([[-9]]))
        self.expect(-3, solution.minimum_total([[0], [4, -3], [2, 0, 9]]))
