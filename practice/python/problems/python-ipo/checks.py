from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(7, solution.find_maximized_capital(2, 0, [2, 5, 8], [0, 1, 7]))
        self.expect(0, solution.find_maximized_capital(3, 0, [3, 4], [1, 2]))
        self.expect(20, solution.find_maximized_capital(2, 3, [8, 5, 9], [2, 3, 4]))
        self.expect(2, solution.find_maximized_capital(1, 2, [0, 7], [0, 4]))
