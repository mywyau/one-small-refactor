from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(2, solution.unique_paths_with_obstacles([[0, 0, 0], [0, 1, 0], [0, 0, 0]]))
        self.expect(0, solution.unique_paths_with_obstacles([[1, 0], [0, 0]]))
        self.expect(0, solution.unique_paths_with_obstacles([[0, 0], [0, 1]]))
        self.expect(3, solution.unique_paths_with_obstacles([[0, 0, 0], [0, 0, 0]]))
