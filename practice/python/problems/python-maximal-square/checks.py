from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(4, solution.maximal_square([["1", "1", "0"], ["1", "1", "1"], ["0", "1", "1"]]))
        self.expect(0, solution.maximal_square([["0", "0"]]))
        self.expect(9, solution.maximal_square([["1", "1", "1"], ["1", "1", "1"], ["1", "1", "1"]]))
        self.expect(1, solution.maximal_square([["1"]]))
