from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect("10001", solution.add_binary("1011", "110"))
        self.expect("0", solution.add_binary("0", "0"))
        self.expect("1000", solution.add_binary("111", "1"))
        self.expect("111", solution.add_binary("101", "10"))
