from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(True, solution.word_pattern("abba", "red blue blue red"))
        self.expect(False, solution.word_pattern("abba", "red blue blue green"))
        self.expect(False, solution.word_pattern("aaaa", "red blue blue red"))
        self.expect(False, solution.word_pattern("ab", "red red"))
        self.expect(False, solution.word_pattern("ab", "red"))
