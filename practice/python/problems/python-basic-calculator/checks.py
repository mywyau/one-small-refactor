from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(3, solution.calculate("7 - (2 + (3 - 1))"))
        self.expect(15, solution.calculate("-(2-5)+12"))
        self.expect(0, solution.calculate("1-(-2+3)"))
        self.expect(123, solution.calculate(" 123 "))
        self.expect(-4, solution.calculate("0-12+8"))
