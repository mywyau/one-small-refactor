from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(True, solution.is_palindrome(1221))
        self.expect(True, solution.is_palindrome(12321))
        self.expect(False, solution.is_palindrome(-121))
        self.expect(False, solution.is_palindrome(120))
        self.expect(True, solution.is_palindrome(0))
        self.expect(False, solution.is_palindrome(2147483647))
