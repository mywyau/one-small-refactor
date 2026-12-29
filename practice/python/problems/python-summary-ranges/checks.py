from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(["-3->-2", "0->1", "5"], solution.summary_ranges([-3, -2, 0, 1, 5]))
        self.expect(["7"], solution.summary_ranges([7]))
        self.expect([], solution.summary_ranges([]))
        self.expect(["-2147483648", "2147483647"], solution.summary_ranges([-2147483648, 2147483647]))
