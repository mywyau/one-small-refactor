from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(3, solution.str_str("cababc", "abc"))
        self.expect(4, solution.str_str("mississippi", "issip"))
        self.expect(-1, solution.str_str("aaaaa", "b"))
        self.expect(0, solution.str_str("test", ""))
        self.expect(2, solution.str_str("ababababca", "abababca"))
