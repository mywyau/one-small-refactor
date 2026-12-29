from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(0, solution.my_sqrt(0))
        self.expect(3, solution.my_sqrt(15))
        self.expect(4, solution.my_sqrt(16))
        self.expect(46340, solution.my_sqrt(2147483647))
        self.expect(1, solution.my_sqrt(1))
