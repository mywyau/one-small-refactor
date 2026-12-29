from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(1, solution.total_n_queens(1))
        self.expect(0, solution.total_n_queens(2))
        self.expect(2, solution.total_n_queens(4))
        self.expect(10, solution.total_n_queens(5))
        self.expect(92, solution.total_n_queens(8))
