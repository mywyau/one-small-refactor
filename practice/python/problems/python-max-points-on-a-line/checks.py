from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(4, solution.max_points([[0, 0], [2, 2], [-2, -2], [4, 4], [1, 3]]))
        self.expect(3, solution.max_points([[3, 0], [3, 5], [3, -6], [4, 2]]))
        self.expect(3, solution.max_points([[1, 4], [5, 4], [9, 4], [3, 9]]))
        self.expect(1, solution.max_points([[1, 1]]))
