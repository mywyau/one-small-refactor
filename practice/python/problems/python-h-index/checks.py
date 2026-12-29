from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(3, solution.h_index([7, 1, 4, 0, 4]))
        self.expect(1, solution.h_index([1, 1, 3]))
        self.expect(0, solution.h_index([0, 0]))
        self.expect(2, solution.h_index([50, 60]))
