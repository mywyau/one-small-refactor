from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(["go    slow", "and steady"], solution.full_justify(["go", "slow", "and", "steady"], 10))
        self.expect(["a  b c", "long  "], solution.full_justify(["a", "b", "c", "long"], 6))
        self.expect(["alone", "a    "], solution.full_justify(["alone", "a"], 5))
        self.expect(["one two   "], solution.full_justify(["one", "two"], 10))
