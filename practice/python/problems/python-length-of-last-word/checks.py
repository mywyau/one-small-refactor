from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(8, solution.length_of_last_word("   one  small refactor  "))
        self.expect(5, solution.length_of_last_word("swift"))
        self.expect(1, solution.length_of_last_word("a b"))
        self.expect(4, solution.length_of_last_word("word   "))
