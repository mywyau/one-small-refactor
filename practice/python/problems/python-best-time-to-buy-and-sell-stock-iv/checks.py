from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(11, solution.max_profit(2, [2, 7, 3, 9, 4]))
        self.expect(7, solution.max_profit(1, [2, 7, 3, 9, 4]))
        self.expect(10, solution.max_profit(9, [4, 2, 6, 1, 7]))
        self.expect(0, solution.max_profit(0, [2, 8]))
        self.expect(0, solution.max_profit(2, [6]))
