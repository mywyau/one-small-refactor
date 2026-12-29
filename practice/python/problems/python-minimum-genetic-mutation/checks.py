from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(2, solution.min_mutation("AACCGGTT", "AAACGGTA", ["AACCGGTA", "AAACGGTA"]))
        self.expect(-1, solution.min_mutation("AAAAAAAA", "CCCCCCCC", ["CAAAAAAA", "CCAAAAAA"]))
        self.expect(1, solution.min_mutation("AACCGGTT", "AACCGGTA", ["AACCGGTA"]))
        self.expect(-1, solution.min_mutation("AAAACCCC", "CCCCCCCC", ["AAAACCCA"]))
