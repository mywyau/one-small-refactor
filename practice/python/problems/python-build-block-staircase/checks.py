from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(3, solution.complete_rows(8))
        self.expect(0, solution.complete_rows(0))
        self.expect(1, solution.complete_rows(1))
        self.expect(1, solution.complete_rows(2))
        self.expect(2, solution.complete_rows(3))
        self.expect(3, solution.complete_rows(6))
        self.expect(140, solution.complete_rows(9999))
