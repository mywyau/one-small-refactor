from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(0, solution.trailing_zeroes(0))
        self.expect(1, solution.trailing_zeroes(8))
        self.expect(7, solution.trailing_zeroes(30))
        self.expect(31, solution.trailing_zeroes(125))
