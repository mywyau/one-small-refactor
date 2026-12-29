from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(6, solution.min_path_sum([[1, 8, 2], [2, 1, 9], [4, 1, 1]]))
        self.expect(9, solution.min_path_sum([[2, 4, 3]]))
        self.expect(13, solution.min_path_sum([[4], [2], [7]]))
        self.expect(0, solution.min_path_sum([[0]]))
