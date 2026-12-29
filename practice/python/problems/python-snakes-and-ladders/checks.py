from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(1, solution.snakes_and_ladders([[-1, -1, -1], [-1, -1, -1], [-1, 9, -1]]))
        self.expect(2, solution.snakes_and_ladders([[-1, -1, -1], [-1, -1, -1], [-1, -1, -1]]))
        self.expect(1, solution.snakes_and_ladders([[-1, 1], [1, -1]]))
        self.expect(-1, solution.snakes_and_ladders([[1, 1, -1], [1, 1, 1], [-1, 1, 1]]))
