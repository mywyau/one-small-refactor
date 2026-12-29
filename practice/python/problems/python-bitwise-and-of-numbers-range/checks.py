from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(4, solution.range_bitwise_and(5, 7))
        self.expect(0, solution.range_bitwise_and(0, 0))
        self.expect(0, solution.range_bitwise_and(1, 2147483647))
        self.expect(12, solution.range_bitwise_and(12, 15))
        self.expect(16, solution.range_bitwise_and(16, 16))
