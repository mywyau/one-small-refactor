from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect("inter", solution.longest_common_prefix(["interview", "internet", "internal"]))
        self.expect("", solution.longest_common_prefix(["abc", "xyz"]))
        self.expect("same", solution.longest_common_prefix(["same", "same"]))
        self.expect("", solution.longest_common_prefix(["", "empty"]))
