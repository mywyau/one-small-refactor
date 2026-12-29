from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(13, solution.max_profit([2, 7, 3, 6, 4, 9]))
        self.expect(4, solution.max_profit([1, 2, 5]))
        self.expect(0, solution.max_profit([7, 5, 3]))
        self.expect(0, solution.max_profit([6]))
