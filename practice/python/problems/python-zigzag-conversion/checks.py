from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect("AEIBDFHJCG", solution.convert("ABCDEFGHIJ", 3))
        self.expect("AGBFCED", solution.convert("ABCDEFG", 4))
        self.expect("solo", solution.convert("solo", 1))
        self.expect("tiny", solution.convert("tiny", 9))
