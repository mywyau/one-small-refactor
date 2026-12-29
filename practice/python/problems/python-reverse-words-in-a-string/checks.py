from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect("speak then listen", solution.reverse_words("  listen   then speak "))
        self.expect("word", solution.reverse_words("word"))
        self.expect("second first", solution.reverse_words("first   second"))
        self.expect("c b a", solution.reverse_words(" a b c "))
